package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzcak extends zzcaq {
    public static final Set<String> zza = CollectionUtils.setOf("top-left", "top-right", "top-center", TtmlNode.CENTER, "bottom-left", "bottom-right", "bottom-center");
    public String zzb = "top-right";
    public boolean zzc = true;
    public int zzd = 0;
    public int zze = 0;
    public int zzf = -1;
    public int zzg = 0;
    public int zzh = 0;
    public int zzi = -1;
    public final Object zzj = new Object();
    public final zzcop zzk;
    public final Activity zzl;
    public zzcqe zzm;
    public ImageView zzn;
    public LinearLayout zzo;
    public final zzcar zzp;
    public PopupWindow zzq;
    public RelativeLayout zzr;
    public ViewGroup zzs;

    public zzcak(zzcop zzcopVar, zzcar zzcarVar) {
        super(zzcopVar, "resize");
        this.zzk = zzcopVar;
        this.zzl = zzcopVar.zzk();
        this.zzp = zzcarVar;
    }

    public final void zza(boolean z) {
        synchronized (this.zzj) {
            PopupWindow popupWindow = this.zzq;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.zzr.removeView((View) this.zzk);
                ViewGroup viewGroup = this.zzs;
                if (viewGroup != null) {
                    viewGroup.removeView(this.zzn);
                    this.zzs.addView((View) this.zzk);
                    this.zzk.zzai(this.zzm);
                }
                if (z) {
                    zzk("default");
                    zzcar zzcarVar = this.zzp;
                    if (zzcarVar != null) {
                        zzcarVar.zzb();
                    }
                }
                this.zzq = null;
                this.zzr = null;
                this.zzs = null;
                this.zzo = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0257 A[Catch: all -> 0x0481, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x000b, B:7:0x0010, B:9:0x0012, B:11:0x001a, B:12:0x001f, B:14:0x0021, B:16:0x002d, B:17:0x0032, B:19:0x0034, B:21:0x003c, B:23:0x004a, B:24:0x005b, B:26:0x0069, B:27:0x007a, B:29:0x0088, B:30:0x0099, B:32:0x00a7, B:33:0x00b8, B:35:0x00c6, B:36:0x00d4, B:38:0x00e2, B:39:0x00e4, B:41:0x00e8, B:43:0x00ec, B:45:0x00f4, B:48:0x00fc, B:52:0x0122, B:58:0x012e, B:59:0x0135, B:61:0x0139, B:88:0x018c, B:89:0x0197, B:90:0x01a2, B:91:0x01ad, B:92:0x01b0, B:93:0x01b8, B:94:0x01bd, B:95:0x01d1, B:96:0x01dc, B:97:0x01df, B:98:0x01e7, B:100:0x01ea, B:102:0x01ed, B:104:0x01f1, B:107:0x01f7, B:108:0x0208, B:111:0x022a, B:113:0x0230, B:114:0x0232, B:117:0x0238, B:119:0x0240, B:120:0x0242, B:121:0x0249, B:122:0x024f, B:125:0x0257, B:126:0x025c, B:128:0x025e, B:130:0x027e, B:132:0x0282, B:134:0x028f, B:135:0x02c8, B:136:0x02cb, B:167:0x0384, B:168:0x038b, B:169:0x0392, B:170:0x0399, B:171:0x03a0, B:172:0x03a6, B:173:0x03ad, B:174:0x03b3, B:175:0x03cb, B:176:0x03ec, B:178:0x03f4, B:179:0x03fb, B:180:0x0421, B:183:0x0424, B:185:0x0434, B:186:0x0439, B:187:0x043e, B:189:0x044e, B:190:0x0463, B:192:0x0465, B:193:0x046a, B:195:0x046c, B:196:0x0471, B:198:0x0473, B:199:0x0478, B:201:0x047a, B:202:0x047f), top: B:207:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025e A[Catch: all -> 0x0481, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x000b, B:7:0x0010, B:9:0x0012, B:11:0x001a, B:12:0x001f, B:14:0x0021, B:16:0x002d, B:17:0x0032, B:19:0x0034, B:21:0x003c, B:23:0x004a, B:24:0x005b, B:26:0x0069, B:27:0x007a, B:29:0x0088, B:30:0x0099, B:32:0x00a7, B:33:0x00b8, B:35:0x00c6, B:36:0x00d4, B:38:0x00e2, B:39:0x00e4, B:41:0x00e8, B:43:0x00ec, B:45:0x00f4, B:48:0x00fc, B:52:0x0122, B:58:0x012e, B:59:0x0135, B:61:0x0139, B:88:0x018c, B:89:0x0197, B:90:0x01a2, B:91:0x01ad, B:92:0x01b0, B:93:0x01b8, B:94:0x01bd, B:95:0x01d1, B:96:0x01dc, B:97:0x01df, B:98:0x01e7, B:100:0x01ea, B:102:0x01ed, B:104:0x01f1, B:107:0x01f7, B:108:0x0208, B:111:0x022a, B:113:0x0230, B:114:0x0232, B:117:0x0238, B:119:0x0240, B:120:0x0242, B:121:0x0249, B:122:0x024f, B:125:0x0257, B:126:0x025c, B:128:0x025e, B:130:0x027e, B:132:0x0282, B:134:0x028f, B:135:0x02c8, B:136:0x02cb, B:167:0x0384, B:168:0x038b, B:169:0x0392, B:170:0x0399, B:171:0x03a0, B:172:0x03a6, B:173:0x03ad, B:174:0x03b3, B:175:0x03cb, B:176:0x03ec, B:178:0x03f4, B:179:0x03fb, B:180:0x0421, B:183:0x0424, B:185:0x0434, B:186:0x0439, B:187:0x043e, B:189:0x044e, B:190:0x0463, B:192:0x0465, B:193:0x046a, B:195:0x046c, B:196:0x0471, B:198:0x0473, B:199:0x0478, B:201:0x047a, B:202:0x047f), top: B:207:0x0007, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzb(java.util.Map<java.lang.String, java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcak.zzb(java.util.Map):void");
    }

    public final void zzc(int i, int i2, boolean z) {
        synchronized (this.zzj) {
            this.zzd = i;
            this.zze = i2;
        }
    }

    public final void zzd(int i, int i2) {
        this.zzd = i;
        this.zze = i2;
    }

    public final boolean zze() {
        boolean z;
        synchronized (this.zzj) {
            z = this.zzq != null;
        }
        return z;
    }
}
