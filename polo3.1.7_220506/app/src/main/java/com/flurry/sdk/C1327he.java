package com.flurry.sdk;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.support.p004v7.widget.ActivityChooserModel;
import android.telephony.TelephonyManager;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.he */
/* loaded from: classes.dex */
public final class C1327he extends AbstractC1394jn {
    public C1327he(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.SESSION_PROPERTIES;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0209  */
    @TargetApi(18)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, Map<String, String>> m19353a(C1054bf bfVar) {
        int i;
        C1005am amVar;
        Exception e;
        Intent registerReceiver;
        HashMap hashMap = new HashMap();
        new HashMap();
        if (bfVar.f2397a) {
            hashMap.put("boot.time", m19352a(Long.toString(System.currentTimeMillis() - SystemClock.elapsedRealtime())));
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            if (Build.VERSION.SDK_INT >= 18) {
                hashMap.put("disk.size.total.internal", m19352a(Long.toString(statFs.getAvailableBlocksLong())));
                hashMap.put("disk.size.available.internal", m19352a(Long.toString(statFs.getAvailableBlocksLong())));
            } else {
                hashMap.put("disk.size.total.internal", m19352a(Long.toString(statFs.getAvailableBlocks())));
                hashMap.put("disk.size.available.internal", m19352a(Long.toString(statFs.getAvailableBlocks())));
            }
            C1005am amVar2 = bfVar.f2398b;
            if (amVar2 != null && !amVar2.f2242a) {
                try {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
                    if (Build.VERSION.SDK_INT >= 18) {
                        hashMap.put("disk.size.total.external", m19352a(Long.toString(statFs2.getAvailableBlocksLong())));
                        hashMap.put("disk.size.available.external", m19352a(Long.toString(statFs2.getAvailableBlocksLong())));
                    } else {
                        hashMap.put("disk.size.total.external", m19352a(Long.toString(statFs2.getAvailableBlocks())));
                        hashMap.put("disk.size.available.external", m19352a(Long.toString(statFs2.getAvailableBlocks())));
                    }
                } catch (Exception e2) {
                    C1150cy.m19609a(5, "SessionPropertiesFrame", e2.getMessage());
                }
            }
            C1065bk.m19790a();
            TelephonyManager telephonyManager = (TelephonyManager) C1038b.m19815a().getSystemService("phone");
            hashMap.put("carrier.name", m19352a(telephonyManager == null ? null : telephonyManager.getNetworkOperatorName()));
            C1065bk.m19790a();
            TelephonyManager telephonyManager2 = (TelephonyManager) C1038b.m19815a().getSystemService("phone");
            hashMap.put("carrier.details", m19352a(telephonyManager2 == null ? null : telephonyManager2.getNetworkOperator()));
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) C1038b.m19815a().getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getMemoryInfo(memoryInfo);
        Map<String, String> a = m19352a(Long.toString(memoryInfo.availMem));
        StringBuilder sb = new StringBuilder("memory.available");
        String str = ".start";
        sb.append(bfVar.f2397a ? str : ".end");
        hashMap.put(sb.toString(), a);
        if (Build.VERSION.SDK_INT >= 16) {
            Map<String, String> a2 = m19352a(Long.toString(memoryInfo.availMem));
            StringBuilder sb2 = new StringBuilder("memory.total");
            sb2.append(bfVar.f2397a ? str : ".end");
            hashMap.put(sb2.toString(), a2);
        }
        boolean z = false;
        int i2 = -1;
        try {
            registerReceiver = C1038b.m19815a().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e3) {
            e = e3;
            i2 = -1;
        }
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("status", -1);
            if (intExtra == 2 || intExtra == 5) {
                z = true;
            }
            i2 = registerReceiver.getIntExtra("level", -1);
            try {
                i = registerReceiver.getIntExtra("scale", -1);
                i2 = i2;
            } catch (Exception e4) {
                e = e4;
                C1150cy.m19609a(5, "SessionPropertiesFrame", "Error getting battery status: ".concat(String.valueOf(e)));
                i = -1;
                float f = i2 / i;
                Map<String, String> a3 = m19352a(Boolean.toString(z));
                StringBuilder sb3 = new StringBuilder("battery.charging");
                sb3.append(bfVar.f2397a ? str : ".end");
                hashMap.put(sb3.toString(), a3);
                Map<String, String> a4 = m19352a(Float.toString(f));
                StringBuilder sb4 = new StringBuilder("battery.remaining");
                if (!bfVar.f2397a) {
                }
                sb4.append(str);
                hashMap.put(sb4.toString(), a4);
                amVar = bfVar.f2398b;
                if (amVar != null) {
                }
                return hashMap;
            }
            float f2 = i2 / i;
            Map<String, String> a32 = m19352a(Boolean.toString(z));
            StringBuilder sb32 = new StringBuilder("battery.charging");
            sb32.append(bfVar.f2397a ? str : ".end");
            hashMap.put(sb32.toString(), a32);
            Map<String, String> a42 = m19352a(Float.toString(f2));
            StringBuilder sb42 = new StringBuilder("battery.remaining");
            if (!bfVar.f2397a) {
                str = ".end";
            }
            sb42.append(str);
            hashMap.put(sb42.toString(), a42);
            amVar = bfVar.f2398b;
            if (amVar != null && amVar.f2242a) {
                hashMap.put("instantapp.name", m19352a(amVar.f2243b));
            }
            return hashMap;
        }
        i = -1;
        float f22 = i2 / i;
        Map<String, String> a322 = m19352a(Boolean.toString(z));
        StringBuilder sb322 = new StringBuilder("battery.charging");
        sb322.append(bfVar.f2397a ? str : ".end");
        hashMap.put(sb322.toString(), a322);
        Map<String, String> a422 = m19352a(Float.toString(f22));
        StringBuilder sb422 = new StringBuilder("battery.remaining");
        if (!bfVar.f2397a) {
        }
        sb422.append(str);
        hashMap.put(sb422.toString(), a422);
        amVar = bfVar.f2398b;
        if (amVar != null) {
            hashMap.put("instantapp.name", m19352a(amVar.f2243b));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m19352a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(LitePalParser.ATTR_VALUE, str);
        return hashMap;
    }
}
