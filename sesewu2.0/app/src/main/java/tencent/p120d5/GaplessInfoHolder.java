package tencent.p120d5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p525q5.Metadata;
import tencent.p680v5.CommentFrame;
import tencent.p680v5.InternalFrame;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.n */
/* loaded from: classes.dex */
public final class GaplessInfoHolder {

    /* renamed from: c */
    public static final Pattern f7281c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public int f7282a = -1;

    /* renamed from: b */
    public int f7283b = -1;

    /* renamed from: a */
    public final boolean m9215a(String str) {
        Matcher matcher = f7281c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            int i = C6958m0.f26345a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f7282a = parseInt;
            this.f7283b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public boolean m9214b(Metadata aVar) {
        int i = 0;
        while (true) {
            Metadata.AbstractC4477b[] bVarArr = aVar.f17734a;
            if (i >= bVarArr.length) {
                return false;
            }
            Metadata.AbstractC4477b bVar = bVarArr[i];
            if (bVar instanceof CommentFrame) {
                CommentFrame fVar = (CommentFrame) bVar;
                if ("iTunSMPB".equals(fVar.f22308c) && m9215a(fVar.f22309d)) {
                    return true;
                }
            } else if (bVar instanceof InternalFrame) {
                InternalFrame jVar = (InternalFrame) bVar;
                if ("com.apple.iTunes".equals(jVar.f22320b) && "iTunSMPB".equals(jVar.f22321c) && m9215a(jVar.f22322d)) {
                    return true;
                }
            } else {
                continue;
            }
            i++;
        }
    }
}
