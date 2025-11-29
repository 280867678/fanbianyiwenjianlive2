package p067e.p170j.p171a.p172a.p179m0;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: e.j.a.a.m0.k */
/* loaded from: classes.dex */
public final class GaplessInfoHolder {

    /* renamed from: c */
    public static final Pattern f13855c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public int f13856a = -1;

    /* renamed from: b */
    public int f13857b = -1;

    /* renamed from: a */
    public boolean m8287a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f13856a = i2;
        this.f13857b = i3;
        return true;
    }

    /* renamed from: a */
    public boolean m8286a(Metadata metadata) {
        for (int i = 0; i < metadata.m19121n(); i++) {
            Metadata.Entry a = metadata.m19122a(i);
            if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                if ("iTunSMPB".equals(commentFrame.f3446d) && m8285a(commentFrame.f3447e)) {
                    return true;
                }
            } else if (a instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a;
                if ("com.apple.iTunes".equals(internalFrame.f3453c) && "iTunSMPB".equals(internalFrame.f3454d) && m8285a(internalFrame.f3455e)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m8285a(String str) {
        Matcher matcher = f13855c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1), 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f13856a = parseInt;
            this.f13857b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m8288a() {
        return (this.f13856a == -1 || this.f13857b == -1) ? false : true;
    }
}
