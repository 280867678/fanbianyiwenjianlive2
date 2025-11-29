package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.gms.internal.ads.zztz;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

@SuppressLint({"HandlerLeak"})
/* loaded from: classes6.dex */
public final class zzty<T extends zztz> extends Handler implements Runnable {
    public final /* synthetic */ zzud zza;
    public final T zzb;
    public final long zzc;
    @Nullable
    public zztv<T> zzd;
    @Nullable
    public IOException zze;
    public int zzf;
    @Nullable
    public Thread zzg;
    public boolean zzh;
    public volatile boolean zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzty(zzud zzudVar, Looper looper, T t, zztv<T> zztvVar, int i, long j) {
        super(looper);
        this.zza = zzudVar;
        this.zzb = t;
        this.zzd = zztvVar;
        this.zzc = j;
    }

    private final void zzd() {
        ExecutorService executorService;
        zzty zztyVar;
        this.zze = null;
        executorService = this.zza.zze;
        zztyVar = this.zza.zzf;
        if (zztyVar != null) {
            executorService.execute(zztyVar);
            return;
        }
        throw null;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i;
        int i2;
        int i3;
        long j;
        if (!this.zzi) {
            int i4 = message.what;
            if (i4 == 0) {
                zzd();
            } else if (i4 != 3) {
                this.zza.zzf = null;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = elapsedRealtime - this.zzc;
                zztv<T> zztvVar = this.zzd;
                if (zztvVar == null) {
                    throw null;
                } else if (this.zzh) {
                    zztvVar.zzG(this.zzb, elapsedRealtime, j2, false);
                } else {
                    int i5 = message.what;
                    if (i5 == 1) {
                        try {
                            zztvVar.zzH(this.zzb, elapsedRealtime, j2);
                        } catch (RuntimeException e) {
                            zzep.zza(Loader.LoadTask.TAG, "Unexpected exception handling load completed", e);
                            this.zza.zzg = new zzuc(e);
                        }
                    } else if (i5 == 2) {
                        IOException iOException = (IOException) message.obj;
                        this.zze = iOException;
                        int i6 = this.zzf + 1;
                        this.zzf = i6;
                        zztx zzt = zztvVar.zzt(this.zzb, elapsedRealtime, j2, iOException, i6);
                        i = zzt.zza;
                        if (i == 3) {
                            this.zza.zzg = this.zze;
                            return;
                        }
                        i2 = zzt.zza;
                        if (i2 != 2) {
                            i3 = zzt.zza;
                            if (i3 == 1) {
                                this.zzf = 1;
                            }
                            j = zzt.zzb;
                            zzc(j != C1080C.TIME_UNSET ? zzt.zzb : Math.min((this.zzf - 1) * 1000, 5000));
                        }
                    }
                }
            } else {
                throw ((Error) message.obj);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = !this.zzh;
                this.zzg = Thread.currentThread();
            }
            if (z) {
                String valueOf = String.valueOf(this.zzb.getClass().getSimpleName());
                zzfl.zza(valueOf.length() != 0 ? "load:".concat(valueOf) : new String("load:"));
                try {
                    this.zzb.zzi();
                    zzfl.zzb();
                } catch (Throwable th) {
                    zzfl.zzb();
                    throw th;
                }
            }
            synchronized (this) {
                this.zzg = null;
                Thread.interrupted();
            }
            if (!this.zzi) {
                sendEmptyMessage(1);
            }
        } catch (IOException e) {
            if (!this.zzi) {
                obtainMessage(2, e).sendToTarget();
            }
        } catch (Error e2) {
            if (!this.zzi) {
                zzep.zza(Loader.LoadTask.TAG, "Unexpected error loading stream", e2);
                obtainMessage(3, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (!this.zzi) {
                zzep.zza(Loader.LoadTask.TAG, "Unexpected exception loading stream", e3);
                obtainMessage(2, new zzuc(e3)).sendToTarget();
            }
        } catch (OutOfMemoryError e4) {
            if (!this.zzi) {
                zzep.zza(Loader.LoadTask.TAG, "OutOfMemory error loading stream", e4);
                obtainMessage(2, new zzuc(e4)).sendToTarget();
            }
        }
    }

    public final void zza(boolean z) {
        this.zzi = z;
        this.zze = null;
        if (hasMessages(0)) {
            this.zzh = true;
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                this.zzh = true;
                this.zzb.zzh();
                Thread thread = this.zzg;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.zza.zzf = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            zztv<T> zztvVar = this.zzd;
            if (zztvVar != null) {
                zztvVar.zzG(this.zzb, elapsedRealtime, elapsedRealtime - this.zzc, true);
                this.zzd = null;
                return;
            }
            throw null;
        }
    }

    public final void zzb(int i) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null && this.zzf > i) {
            throw iOException;
        }
    }

    public final void zzc(long j) {
        zzty zztyVar;
        zztyVar = this.zza.zzf;
        zzdy.zzf(zztyVar == null);
        this.zza.zzf = this;
        if (j > 0) {
            sendEmptyMessageDelayed(0, j);
        } else {
            zzd();
        }
    }
}
