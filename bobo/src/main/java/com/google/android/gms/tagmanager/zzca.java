package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzdvl;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.LinkedBlockingQueue;

final class zzca extends Thread implements zzbz {
    private static zzca zzkfz;
    private volatile boolean mClosed = false;
    private final Context mContext;
    private volatile boolean zzcir = false;
    private final LinkedBlockingQueue<Runnable> zzkfy = new LinkedBlockingQueue<>();
    private volatile zzcc zzkga;

    private zzca(Context context) {
        super("GAThread");
        this.mContext = context != null ? context.getApplicationContext() : context;
        start();
    }

    static zzca zzei(Context context) {
        if (zzkfz == null) {
            zzkfz = new zzca(context);
        }
        return zzkfz;
    }

    public final void run() {
        while (true) {
            boolean z = this.mClosed;
            try {
                Runnable take = this.zzkfy.take();
                if (!this.zzcir) {
                    take.run();
                }
            } catch (InterruptedException e) {
                zzdj.zzct(e.toString());
            } catch (Throwable th) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                PrintStream printStream = new PrintStream(byteArrayOutputStream);
                zzdvl.zza(th, printStream);
                printStream.flush();
                String str = new String(byteArrayOutputStream.toByteArray());
                zzdj.e(str.length() != 0 ? "Error on Google TagManager Thread: ".concat(str) : new String("Error on Google TagManager Thread: "));
                zzdj.e("Google TagManager is shutting down.");
                this.zzcir = true;
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbz
    public final void zzl(Runnable runnable) {
        this.zzkfy.add(runnable);
    }

    @Override // com.google.android.gms.tagmanager.zzbz
    public final void zzlq(String str) {
        zzl(new zzcb(this, this, System.currentTimeMillis(), str));
    }
}
