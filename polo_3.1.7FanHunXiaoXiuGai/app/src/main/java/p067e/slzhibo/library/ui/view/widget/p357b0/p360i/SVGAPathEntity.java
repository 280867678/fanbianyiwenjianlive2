package p067e.slzhibo.library.ui.view.widget.p357b0.p360i;

import android.graphics.Path;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Set;
import java.util.StringTokenizer;
import kotlin.text.StringsKt__StringsKt;
import p509g.p514i.p516b.Intrinsics;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2766a(android.graphics.Path r16, java.lang.String r17, java.util.StringTokenizer r18) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i.SVGAPathEntity.m2766a(android.graphics.Path, java.lang.String, java.util.StringTokenizer):void");
    }
}
