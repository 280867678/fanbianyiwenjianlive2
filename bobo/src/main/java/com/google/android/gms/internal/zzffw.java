package com.google.android.gms.internal;

import com.google.android.gms.internal.zzffu;
import java.io.IOException;

public final class zzffw extends zzffu<zzffw, zza> implements zzfhg {
    private static volatile zzfhk<zzffw> zzbbk;
    private static final zzffw zzphr;
    private int zzphq;

    public static final class zza extends zzffu.zza<zzffw, zza> implements zzfhg {
        private zza() {
            super(zzffw.zzphr);
        }

        /* synthetic */ zza(zzffx zzffx) {
            this();
        }

        public final zza zzlt(int i) {
            zzcxr();
            ((zzffw) this.zzpgv).setValue(i);
            return this;
        }
    }

    static {
        zzffw zzffw = new zzffw();
        zzphr = zzffw;
        zzffw.zza(zzffu.zzg.zzphh, (Object) null, (Object) null);
        zzffw.zzpgr.zzbiy();
    }

    private zzffw() {
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private final void setValue(int i) {
        this.zzphq = i;
    }

    public static zza zzcxw() {
        zzffw zzffw = zzphr;
        zzffu.zza zza2 = (zzffu.zza) zzffw.zza(zzffu.zzg.zzphj, (Object) null, (Object) null);
        zza2.zza((zzffu) zzffw);
        return (zza) zza2;
    }

    public static zzffw zzcxx() {
        return zzphr;
    }

    public final int getValue() {
        return this.zzphq;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzffu
    public final Object zza(int i, Object obj, Object obj2) {
        boolean z;
        boolean z2 = true;
        switch (zzffx.zzbbi[i - 1]) {
            case 1:
                return new zzffw();
            case 2:
                return zzphr;
            case 3:
                return null;
            case 4:
                return new zza(null);
            case 5:
                zzffu.zzh zzh = (zzffu.zzh) obj;
                zzffw zzffw = (zzffw) obj2;
                boolean z3 = this.zzphq != 0;
                int i2 = this.zzphq;
                if (zzffw.zzphq == 0) {
                    z2 = false;
                }
                this.zzphq = zzh.zza(z3, i2, z2, zzffw.zzphq);
                return this;
            case 6:
                zzffb zzffb = (zzffb) obj;
                if (((zzffm) obj2) != null) {
                    boolean z4 = false;
                    while (!z4) {
                        try {
                            int zzcvt = zzffb.zzcvt();
                            if (zzcvt != 0) {
                                if (zzcvt != 8) {
                                    if ((zzcvt & 7) == 4) {
                                        z = false;
                                    } else {
                                        if (this.zzpgr == zzfio.zzczu()) {
                                            this.zzpgr = zzfio.zzczv();
                                        }
                                        z = this.zzpgr.zzb(zzcvt, zzffb);
                                    }
                                    if (!z) {
                                    }
                                } else {
                                    this.zzphq = zzffb.zzcvw();
                                }
                            }
                            z4 = true;
                        } catch (zzfge e) {
                            throw new RuntimeException(e.zzi(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new zzfge(e2.getMessage()).zzi(this));
                        }
                    }
                    break;
                } else {
                    throw new NullPointerException();
                }
            case 7:
                break;
            case 8:
                if (zzbbk == null) {
                    synchronized (zzffw.class) {
                        if (zzbbk == null) {
                            zzbbk = new zzffu.zzb(zzphr);
                        }
                    }
                }
                return zzbbk;
            case 9:
                return (byte) 1;
            case 10:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
        return zzphr;
    }

    @Override // com.google.android.gms.internal.zzfhe, com.google.android.gms.internal.zzffu
    public final void zza(zzffg zzffg) throws IOException {
        int i = this.zzphq;
        if (i != 0) {
            zzffg.zzaa(1, i);
        }
        this.zzpgr.zza(zzffg);
    }

    @Override // com.google.android.gms.internal.zzfhe, com.google.android.gms.internal.zzffu
    public final int zzho() {
        int i = this.zzpgs;
        if (i != -1) {
            return i;
        }
        int i2 = this.zzphq;
        int i3 = 0;
        if (i2 != 0) {
            i3 = 0 + zzffg.zzad(1, i2);
        }
        int zzho = i3 + this.zzpgr.zzho();
        this.zzpgs = zzho;
        return zzho;
    }
}
