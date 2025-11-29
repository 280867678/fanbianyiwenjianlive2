package com.opensource.svgaplayer.entities;

import android.graphics.Path;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Set;
import java.util.StringTokenizer;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m10020e = {"Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "", "originValue", "", "(Ljava/lang/String;)V", "cachedPath", "Landroid/graphics/Path;", "replacedValue", "buildPath", "", "toPath", "operate", "finalPath", "method", "args", "Ljava/util/StringTokenizer;", "library_release"})
/* renamed from: com.opensource.svgaplayer.entities.b */
/* loaded from: classes4.dex */
public final class C11169b {

    /* renamed from: a */
    private final String f38190a;

    /* renamed from: b */
    private Path f38191b;

    public C11169b(@AbstractC21186d String originValue) {
        C19563ae.m10736f(originValue, "originValue");
        this.f38190a = C19769o.m9595e((CharSequence) originValue, (CharSequence) C16737c.f52602r, false, 2, (Object) null) ? C19769o.m9794a(originValue, C16737c.f52602r, ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, (Object) null) : originValue;
    }

    /* renamed from: a */
    public final void m34423a(@AbstractC21186d Path toPath) {
        Set set;
        C19563ae.m10736f(toPath, "toPath");
        Path path = this.f38191b;
        if (path != null) {
            toPath.set(path);
            return;
        }
        Path path2 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.f38190a, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String segment = stringTokenizer.nextToken();
            C19563ae.m10749b(segment, "segment");
            if (!(segment.length() == 0)) {
                set = C11170c.f38192a;
                if (set.contains(segment)) {
                    if (C19563ae.m10758a((Object) segment, (Object) "Z") || C19563ae.m10758a((Object) segment, (Object) "z")) {
                        m34422a(path2, segment, new StringTokenizer("", ""));
                    }
                    str = segment;
                } else {
                    m34422a(path2, str, new StringTokenizer(segment, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.f38191b = path2;
        toPath.set(path2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m34422a(android.graphics.Path r16, java.lang.String r17, java.util.StringTokenizer r18) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opensource.svgaplayer.entities.C11169b.m34422a(android.graphics.Path, java.lang.String, java.util.StringTokenizer):void");
    }
}
