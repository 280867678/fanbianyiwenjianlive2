package e.j.a.a.m0;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: GaplessInfoHolder.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f9226c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a  reason: collision with root package name */
    public int f9227a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f9228b = -1;

    public boolean a(int i2) {
        int i3 = i2 >> 12;
        int i4 = i2 & 4095;
        if (i3 <= 0 && i4 <= 0) {
            return false;
        }
        this.f9227a = i3;
        this.f9228b = i4;
        return true;
    }

    public boolean a(Metadata metadata) {
        for (int i2 = 0; i2 < metadata.n(); i2++) {
            Metadata.Entry a2 = metadata.a(i2);
            if (a2 instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a2;
                if ("iTunSMPB".equals(commentFrame.f2459d) && a(commentFrame.f2460e)) {
                    return true;
                }
            } else if (a2 instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a2;
                if ("com.apple.iTunes".equals(internalFrame.f2466c) && "iTunSMPB".equals(internalFrame.f2467d) && a(internalFrame.f2468e)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final boolean a(String str) {
        Matcher matcher = f9226c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1), 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f9227a = parseInt;
            this.f9228b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f9227a == -1 || this.f9228b == -1) ? false : true;
    }
}
