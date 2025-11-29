package p067e.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Path;
import android.support.p001v4.graphics.PaintCompat;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Set;
import java.util.StringTokenizer;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt;

import p067e.p103c.p104a.p113k.EncryptManager;
import p067e.slzhibo.library.ui.view.widget.svga.utils.SVGAStructs;
import p509g.p514i.p516b.Intrinsics;
import kotlin.jvm.internal.Intrinsics;
import p509g.p521m.StringsJVM;

/* renamed from: e.t.a.h.f.k.b0.i.b */
/* loaded from: classes2.dex */
public final class SVGAPathEntity {

    /* renamed from: a */
    public final String f19119a;

    /* renamed from: b */
    public Path f19120b;

    public SVGAPathEntity(String str) {
        Intrinsics.m373b(str, "originValue");
        this.f19119a = StringsKt__StringsKt.m73a((CharSequence) str, (CharSequence) ",", false, 2, (Object) null) ? StringsJVM.m332a(str, ",", ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, (Object) null) : str;
    }

    /* renamed from: a */
    public final void m2767a(Path path) {
        Set set;
        Intrinsics.m373b(path, "toPath");
        Path path2 = this.f19120b;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        Path path3 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.f19119a, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            Intrinsics.m377a((Object) nextToken, "segment");
            if (!(nextToken.length() == 0)) {
                set = C5799c.f19121a;
                if (set.contains(nextToken)) {
                    if (Intrinsics.m378a((Object) nextToken, (Object) "Z") || Intrinsics.m378a((Object) nextToken, (Object) "z")) {
                        m2766a(path3, nextToken, new StringTokenizer("", ""));
                    }
                    str = nextToken;
                } else {
                    m2766a(path3, str, new StringTokenizer(nextToken, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.f19120b = path3;
        path.set(path3);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2766a(Path path, String str, StringTokenizer stringTokenizer) {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String nextToken = stringTokenizer.nextToken();
                Intrinsics.m377a((Object) nextToken, "s");
                if (!(nextToken.length() == 0)) {
                    if (i == 0) {
                        f = Float.parseFloat(nextToken);
                    }
                    if (i == 1) {
                        f2 = Float.parseFloat(nextToken);
                    }
                    if (i == 2) {
                        f3 = Float.parseFloat(nextToken);
                    }
                    if (i == 3) {
                        f4 = Float.parseFloat(nextToken);
                    }
                    if (i == 4) {
                        f5 = Float.parseFloat(nextToken);
                    }
                    if (i == 5) {
                        f6 = Float.parseFloat(nextToken);
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        SVGAStructs aVar = new SVGAStructs(0.0f, 0.0f, 0.0f);
        if (Intrinsics.m378a((Object) str, (Object) "M")) {
            path.moveTo(f, f2);
            aVar = new SVGAStructs(f, f2, 0.0f);
        } else if (Intrinsics.m378a((Object) str, (Object) PaintCompat.EM_STRING)) {
            path.rMoveTo(f, f2);
            aVar = new SVGAStructs(aVar.m2754a() + f, aVar.m2753b() + f2, 0.0f);
            if (!Intrinsics.m378a((Object) str, (Object) "L")) {
                path.lineTo(f, f2);
            } else if (Intrinsics.m378a((Object) str, (Object) "l")) {
                path.rLineTo(f, f2);
            }
            if (!Intrinsics.m378a((Object) str, (Object) "C")) {
                path.cubicTo(f, f2, f3, f4, f5, f6);
            } else if (Intrinsics.m378a((Object) str, (Object) "c")) {
                path.rCubicTo(f, f2, f3, f4, f5, f6);
            }
            if (!Intrinsics.m378a((Object) str, (Object) "Q")) {
                path.quadTo(f, f2, f3, f4);
            } else if (Intrinsics.m378a((Object) str, (Object) EncryptManager.f13051a)) {
                path.rQuadTo(f, f2, f3, f4);
            }
            if (!Intrinsics.m378a((Object) str, (Object) "H")) {
                path.lineTo(f, aVar.m2753b());
            } else if (Intrinsics.m378a((Object) str, (Object) "h")) {
                path.rLineTo(f, 0.0f);
            }
            if (!Intrinsics.m378a((Object) str, (Object) "V")) {
                path.lineTo(aVar.m2754a(), f);
            } else if (Intrinsics.m378a((Object) str, (Object) "v")) {
                path.rLineTo(0.0f, f);
            }
            if (!Intrinsics.m378a((Object) str, (Object) "Z")) {
                path.close();
                return;
            } else if (Intrinsics.m378a((Object) str, (Object) "z")) {
                path.close();
                return;
            } else {
                return;
            }
        }
        if (!Intrinsics.m378a((Object) str, (Object) "L")) {
        }
        if (!Intrinsics.m378a((Object) str, (Object) "C")) {
        }
        if (!Intrinsics.m378a((Object) str, (Object) "Q")) {
        }
        if (!Intrinsics.m378a((Object) str, (Object) "H")) {
        }
        if (!Intrinsics.m378a((Object) str, (Object) "V")) {
        }
        if (!Intrinsics.m378a((Object) str, (Object) "Z")) {
        }
    }
}
