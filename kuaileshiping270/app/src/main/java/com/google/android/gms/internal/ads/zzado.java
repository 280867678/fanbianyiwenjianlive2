package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzado implements zzafc {
    public final List<zzab> zza;

    public zzado() {
        this(0);
    }

    private final zzaes zzb(zzafb zzafbVar) {
        return new zzaes(zzd(zzafbVar));
    }

    private final zzafg zzc(zzafb zzafbVar) {
        return new zzafg(zzd(zzafbVar));
    }

    private final List<zzab> zzd(zzafb zzafbVar) {
        String str;
        int i;
        List<byte[]> list;
        zzfd zzfdVar = new zzfd(zzafbVar.zzd);
        List<zzab> list2 = this.zza;
        while (zzfdVar.zza() > 0) {
            int zzk = zzfdVar.zzk();
            int zzc = zzfdVar.zzc() + zzfdVar.zzk();
            if (zzk == 134) {
                list2 = new ArrayList<>();
                int zzk2 = zzfdVar.zzk() & 31;
                for (int i2 = 0; i2 < zzk2; i2++) {
                    String zzx = zzfdVar.zzx(3, zzfpt.zzc);
                    int zzk3 = zzfdVar.zzk();
                    int i3 = zzk3 & 128;
                    if (i3 != 0) {
                        i = zzk3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte zzk4 = (byte) zzfdVar.zzk();
                    zzfdVar.zzG(1);
                    if (i3 != 0) {
                        int i4 = zzea.zza;
                        list = Collections.singletonList((zzk4 & 64) != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    zzz zzzVar = new zzz();
                    zzzVar.zzS(str);
                    zzzVar.zzK(zzx);
                    zzzVar.zzu(i);
                    zzzVar.zzI(list);
                    list2.add(zzzVar.zzY());
                }
            }
            zzfdVar.zzF(zzc);
        }
        return list2;
    }

    @Override // com.google.android.gms.internal.ads.zzafc
    @Nullable
    public final zzafe zza(int i, zzafb zzafbVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new zzaei(new zzaef(zzafbVar.zzb));
            }
            if (i == 21) {
                return new zzaei(new zzaed());
            }
            if (i == 27) {
                return new zzaei(new zzaea(zzb(zzafbVar), false, false));
            }
            if (i == 36) {
                return new zzaei(new zzaec(zzb(zzafbVar)));
            }
            if (i == 89) {
                return new zzaei(new zzadq(zzafbVar.zzc));
            }
            if (i == 138) {
                return new zzaei(new zzadp(zzafbVar.zzb));
            }
            if (i == 172) {
                return new zzaei(new zzadk(zzafbVar.zzb));
            }
            if (i == 257) {
                return new zzaer(new zzaeh("application/vnd.dvb.ait"));
            }
            if (i != 128) {
                if (i != 129) {
                    if (i == 134) {
                        return new zzaer(new zzaeh(MimeTypes.APPLICATION_SCTE35));
                    }
                    if (i != 135) {
                        switch (i) {
                            case 15:
                                return new zzaei(new zzadn(false, zzafbVar.zzb));
                            case 16:
                                return new zzaei(new zzadw(zzc(zzafbVar)));
                            case 17:
                                return new zzaei(new zzaee(zzafbVar.zzb));
                            default:
                                return null;
                        }
                    }
                }
                return new zzaei(new zzadh(zzafbVar.zzb));
            }
        }
        return new zzaei(new zzadt(zzc(zzafbVar)));
    }

    public zzado(int i) {
        this.zza = zzfss.zzo();
    }
}
