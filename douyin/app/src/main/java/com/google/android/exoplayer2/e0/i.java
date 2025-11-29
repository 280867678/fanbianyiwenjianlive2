package com.google.android.exoplayer2.e0;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: GaplessInfoHolder.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: d  reason: collision with root package name */
    private static final String f4632d = "com.apple.iTunes";
    private static final String e = "iTunSMPB";

    /* renamed from: a  reason: collision with root package name */
    public int f4633a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f4634b = -1;

    /* renamed from: c  reason: collision with root package name */
    public static final a.b f4631c = new a();
    private static final Pattern f = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* compiled from: GaplessInfoHolder.java */
    /* loaded from: classes.dex */
    static class a implements a.b {
        a() {
        }

        @Override // com.google.android.exoplayer2.metadata.id3.a.b
        public boolean a(int i, int i2, int i3, int i4, int i5) {
            return i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2);
        }
    }

    public boolean a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f4633a = i2;
        this.f4634b = i3;
        return true;
    }

    public boolean a(Metadata metadata) {
        for (int i = 0; i < metadata.a(); i++) {
            Metadata.Entry a2 = metadata.a(i);
            if (a2 instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a2;
                if (e.equals(commentFrame.q0) && a(commentFrame.r0)) {
                    return true;
                }
            } else if (a2 instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) a2;
                if (f4632d.equals(internalFrame.p0) && e.equals(internalFrame.q0) && a(internalFrame.r0)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private boolean a(String str) {
        Matcher matcher = f.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1), 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f4633a = parseInt;
            this.f4634b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f4633a == -1 || this.f4634b == -1) ? false : true;
    }
}
