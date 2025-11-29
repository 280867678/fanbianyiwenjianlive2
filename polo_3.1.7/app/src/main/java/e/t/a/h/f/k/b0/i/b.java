package e.t.a.h.f.k.b0.i;

import android.graphics.Path;
import com.slzhibo.library.utils.ConstantUtils;
import g.i.b.d;
import g.m.k;
import java.util.Set;
import java.util.StringTokenizer;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SVGAPathEntity.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f13194a;

    /* renamed from: b  reason: collision with root package name */
    public Path f13195b;

    public b(String str) {
        d.b(str, "originValue");
        this.f13194a = StringsKt__StringsKt.a((CharSequence) str, (CharSequence) ",", false, 2, (Object) null) ? k.a(str, ",", ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, (Object) null) : str;
    }

    public final void a(Path path) {
        Set set;
        d.b(path, "toPath");
        Path path2 = this.f13195b;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        Path path3 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.f13194a, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            d.a((Object) nextToken, "segment");
            if (!(nextToken.length() == 0)) {
                set = c.f13196a;
                if (set.contains(nextToken)) {
                    if (d.a((Object) nextToken, (Object) "Z") || d.a((Object) nextToken, (Object) "z")) {
                        a(path3, nextToken, new StringTokenizer("", ""));
                    }
                    str = nextToken;
                } else {
                    a(path3, str, new StringTokenizer(nextToken, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.f13195b = path3;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.graphics.Path r16, java.lang.String r17, java.util.StringTokenizer r18) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.b0.i.b.a(android.graphics.Path, java.lang.String, java.util.StringTokenizer):void");
    }
}
