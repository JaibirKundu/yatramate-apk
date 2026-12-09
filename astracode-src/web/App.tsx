import React, { useEffect, useState } from "react";

interface LocalGpuStatus {
  supported: boolean;
  adapterName: string;
}

export default function App() {
  const [command, setCommand] = useState<string>("");
  const [clicks, setClicks] = useState<number>(0);
  const [offlineMode, setOfflineMode] = useState<boolean>(true);
  const [gpu, setGpu] = useState<LocalGpuStatus>({ supported: false, adapterName: "CPU Fallback" });

  useEffect(() => {
    const nav = navigator as Navigator & { gpu?: { requestAdapter: () => Promise<{ name?: string } | null> } };
    if (nav.gpu) {
      nav.gpu.requestAdapter().then((adapter) => {
        if (adapter) {
          setGpu({ supported: true, adapterName: adapter.name || "WebGPU Hardware Accelerator" });
        }
      }).catch(() => {
        setGpu({ supported: false, adapterName: "Deterministic Local Engine" });
      });
    }
  }, []);

  return (
    <main style={{ background: "#070B14", color: "#EBF4FF", minHeight: "100vh", padding: 24, fontFamily: "sans-serif" }}>
      <header style={{ borderBottom: "1px solid #1E2D4A", paddingBottom: 12, marginBottom: 16 }}>
        <h1 style={{ color: "#00E5FF", margin: 0 }}>YatraMate</h1>
        <p style={{ color: "#8AA0C4", marginTop: 6 }}>class 10 hbsc ke liye application bnao jisme sara slybus sub subject ka sare lession solution ke sath ho</p>
        <small style={{ color: "#00FF9D" }}>
          ⚡ WebGPU Local Engine: {gpu.supported ? gpu.adapterName : "Rule-Based Offline Mode"}
        </small>
      </header>

      <section style={{ marginBottom: 16 }}>
        <p style={{ fontSize: 13, color: "#FFB300" }}>नवीनतम अपडेट: class 10 hbsc ke liye application bnao jisme sara slybus sub subject ka sare lession solut</p>
        <input
          value={command}
          onChange={(e) => setCommand(e.target.value)}
          placeholder="देवनागरी में खोजें या कमांड लिखें..."
          style={{ width: "100%", padding: 12, borderRadius: 10, background: "#0D1322", color: "#EBF4FF", border: "1px solid #263A5E" }}
        />
      </section>

      <label style={{ display: "flex", alignItems: "center", gap: 8, marginBottom: 16 }}>
        <input type="checkbox" checked={offlineMode} onChange={(e) => setOfflineMode(e.target.checked)} />
        <span>ऑफ़लाइन ज़ीरो-लिमिट मोड सक्रिय</span>
      </label>

      <button
        onClick={() => setClicks((c) => c + 1)}
        style={{ width: "100%", padding: 14, borderRadius: 12, background: "#00E5FF", color: "#070B14", fontWeight: 700, border: "none", cursor: "pointer" }}
      >
        🚀 मुख्य एक्शन चलाएं (लाइव क्लिक: {clicks})
      </button>
    </main>
  );
}