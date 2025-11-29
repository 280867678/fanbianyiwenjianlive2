package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzbo;
import com.google.android.gms.internal.zzbq;
import com.google.android.gms.internal.zzbr;
import com.google.android.gms.internal.zzdja;
import com.google.android.gms.internal.zzdje;
import com.google.android.gms.internal.zzdji;
import com.google.android.gms.tagmanager.zzei;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Container {
    private final Context mContext;
    private final String zzkdd;
    private final DataLayer zzkde;
    private zzfc zzkdf;
    private Map<String, FunctionCallMacroCallback> zzkdg = new HashMap();
    private Map<String, FunctionCallTagCallback> zzkdh = new HashMap();
    private volatile long zzkdi;
    private volatile String zzkdj = "";

    public interface FunctionCallMacroCallback {
        Object getValue(String str, Map<String, Object> map);
    }

    public interface FunctionCallTagCallback {
        void execute(String str, Map<String, Object> map);
    }

    /* access modifiers changed from: package-private */
    public class zza implements zzan {
        private zza() {
        }

        @Override // com.google.android.gms.tagmanager.zzan
        public final Object zzd(String str, Map<String, Object> map) {
            FunctionCallMacroCallback zzlb = Container.this.zzlb(str);
            if (zzlb == null) {
                return null;
            }
            return zzlb.getValue(str, map);
        }
    }

    /* access modifiers changed from: package-private */
    public class zzb implements zzan {
        private zzb() {
        }

        @Override // com.google.android.gms.tagmanager.zzan
        public final Object zzd(String str, Map<String, Object> map) {
            FunctionCallTagCallback zzlc = Container.this.zzlc(str);
            if (zzlc != null) {
                zzlc.execute(str, map);
            }
            return zzgk.zzbgr();
        }
    }

    Container(Context context, DataLayer dataLayer, String str, long j, zzbr zzbr) {
        this.mContext = context;
        this.zzkde = dataLayer;
        this.zzkdd = str;
        this.zzkdi = j;
        zzbo zzbo = zzbr.zzyi;
        if (zzbo != null) {
            try {
                zza(zzdja.zza(zzbo));
            } catch (zzdji e) {
                String valueOf = String.valueOf(zzbo);
                String zzdji = e.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46 + String.valueOf(zzdji).length());
                sb.append("Not loading resource: ");
                sb.append(valueOf);
                sb.append(" because it is invalid: ");
                sb.append(zzdji);
                zzdj.e(sb.toString());
            }
            if (zzbr.zzyh != null) {
                zza(zzbr.zzyh);
                return;
            }
            return;
        }
        throw new NullPointerException();
    }

    Container(Context context, DataLayer dataLayer, String str, long j, zzdje zzdje) {
        this.mContext = context;
        this.zzkde = dataLayer;
        this.zzkdd = str;
        this.zzkdi = 0;
        zza(zzdje);
    }

    private final void zza(zzdje zzdje) {
        this.zzkdj = zzdje.getVersion();
        String str = this.zzkdj;
        zzei.zzbfo().zzbfp().equals(zzei.zza.CONTAINER_DEBUG);
        zza(new zzfc(this.mContext, zzdje, this.zzkde, new zza(), new zzb(), new zzdr()));
        if (getBoolean("_gtm.loadEventEnabled")) {
            this.zzkde.pushEvent("gtm.load", DataLayer.mapOf("gtm.id", this.zzkdd));
        }
    }

    private final synchronized void zza(zzfc zzfc) {
        this.zzkdf = zzfc;
    }

    private final void zza(zzbq[] zzbqArr) {
        ArrayList arrayList = new ArrayList();
        for (zzbq zzbq : zzbqArr) {
            arrayList.add(zzbq);
        }
        zzbdu().zzam(arrayList);
    }

    private final synchronized zzfc zzbdu() {
        return this.zzkdf;
    }

    public boolean getBoolean(String str) {
        String sb;
        zzfc zzbdu = zzbdu();
        if (zzbdu == null) {
            sb = "getBoolean called for closed container.";
        } else {
            try {
                return zzgk.zzf(zzbdu.zzlw(str).getObject()).booleanValue();
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 66);
                sb2.append("Calling getBoolean() threw an exception: ");
                sb2.append(message);
                sb2.append(" Returning default value.");
                sb = sb2.toString();
            }
        }
        zzdj.e(sb);
        return zzgk.zzbgp().booleanValue();
    }

    public String getContainerId() {
        return this.zzkdd;
    }

    public double getDouble(String str) {
        String sb;
        zzfc zzbdu = zzbdu();
        if (zzbdu == null) {
            sb = "getDouble called for closed container.";
        } else {
            try {
                return zzgk.zze(zzbdu.zzlw(str).getObject()).doubleValue();
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 65);
                sb2.append("Calling getDouble() threw an exception: ");
                sb2.append(message);
                sb2.append(" Returning default value.");
                sb = sb2.toString();
            }
        }
        zzdj.e(sb);
        return zzgk.zzbgo().doubleValue();
    }

    public long getLastRefreshTime() {
        return this.zzkdi;
    }

    public long getLong(String str) {
        String sb;
        zzfc zzbdu = zzbdu();
        if (zzbdu == null) {
            sb = "getLong called for closed container.";
        } else {
            try {
                return zzgk.zzd(zzbdu.zzlw(str).getObject()).longValue();
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 63);
                sb2.append("Calling getLong() threw an exception: ");
                sb2.append(message);
                sb2.append(" Returning default value.");
                sb = sb2.toString();
            }
        }
        zzdj.e(sb);
        return zzgk.zzbgn().longValue();
    }

    public String getString(String str) {
        String sb;
        zzfc zzbdu = zzbdu();
        if (zzbdu == null) {
            sb = "getString called for closed container.";
        } else {
            try {
                return zzgk.zzb(zzbdu.zzlw(str).getObject());
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 65);
                sb2.append("Calling getString() threw an exception: ");
                sb2.append(message);
                sb2.append(" Returning default value.");
                sb = sb2.toString();
            }
        }
        zzdj.e(sb);
        return zzgk.zzbgr();
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    public void registerFunctionCallMacroCallback(String str, FunctionCallMacroCallback functionCallMacroCallback) {
        if (functionCallMacroCallback != null) {
            synchronized (this.zzkdg) {
                this.zzkdg.put(str, functionCallMacroCallback);
            }
            return;
        }
        throw new NullPointerException("Macro handler must be non-null");
    }

    public void registerFunctionCallTagCallback(String str, FunctionCallTagCallback functionCallTagCallback) {
        if (functionCallTagCallback != null) {
            synchronized (this.zzkdh) {
                this.zzkdh.put(str, functionCallTagCallback);
            }
            return;
        }
        throw new NullPointerException("Tag callback must be non-null");
    }

    /* access modifiers changed from: package-private */
    public final void release() {
        this.zzkdf = null;
    }

    public void unregisterFunctionCallMacroCallback(String str) {
        synchronized (this.zzkdg) {
            this.zzkdg.remove(str);
        }
    }

    public void unregisterFunctionCallTagCallback(String str) {
        synchronized (this.zzkdh) {
            this.zzkdh.remove(str);
        }
    }

    public final String zzbdt() {
        return this.zzkdj;
    }

    /* access modifiers changed from: package-private */
    public final FunctionCallMacroCallback zzlb(String str) {
        FunctionCallMacroCallback functionCallMacroCallback;
        synchronized (this.zzkdg) {
            functionCallMacroCallback = this.zzkdg.get(str);
        }
        return functionCallMacroCallback;
    }

    public final FunctionCallTagCallback zzlc(String str) {
        FunctionCallTagCallback functionCallTagCallback;
        synchronized (this.zzkdh) {
            functionCallTagCallback = this.zzkdh.get(str);
        }
        return functionCallTagCallback;
    }

    public final void zzld(String str) {
        zzbdu().zzld(str);
    }
}
