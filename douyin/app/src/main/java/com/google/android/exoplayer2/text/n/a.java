package com.google.android.exoplayer2.text.n;

import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: SubripDecoder.java */
/* loaded from: classes.dex */
public final class a extends com.google.android.exoplayer2.text.a {
    private static final String p = "SubripDecoder";
    private static final String q = "(?:(\\d+):)?(\\d+):(\\d+),(\\d+)";
    private static final Pattern r = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");
    private final StringBuilder o = new StringBuilder();

    public a() {
        super(p);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.text.a
    public b a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        l lVar = new l();
        q qVar = new q(bArr, i);
        while (true) {
            String k = qVar.k();
            if (k == null) {
                break;
            } else if (k.length() != 0) {
                try {
                    Integer.parseInt(k);
                    String k2 = qVar.k();
                    if (k2 == null) {
                        Log.w(p, "Unexpected end");
                        break;
                    }
                    Matcher matcher = r.matcher(k2);
                    if (matcher.matches()) {
                        boolean z2 = true;
                        lVar.a(a(matcher, 1));
                        if (!TextUtils.isEmpty(matcher.group(6))) {
                            lVar.a(a(matcher, 6));
                        } else {
                            z2 = false;
                        }
                        this.o.setLength(0);
                        while (true) {
                            String k3 = qVar.k();
                            if (TextUtils.isEmpty(k3)) {
                                break;
                            }
                            if (this.o.length() > 0) {
                                this.o.append("<br>");
                            }
                            this.o.append(k3.trim());
                        }
                        arrayList.add(new Cue(Html.fromHtml(this.o.toString())));
                        if (z2) {
                            arrayList.add(null);
                        }
                    } else {
                        Log.w(p, "Skipping invalid timing: " + k2);
                    }
                } catch (NumberFormatException unused) {
                    Log.w(p, "Skipping invalid index: " + k);
                }
            }
        }
        Cue[] cueArr = new Cue[arrayList.size()];
        arrayList.toArray(cueArr);
        return new b(cueArr, lVar.b());
    }

    private static long a(Matcher matcher, int i) {
        return ((Long.parseLong(matcher.group(i + 1)) * 60 * 60 * 1000) + (Long.parseLong(matcher.group(i + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i + 3)) * 1000) + Long.parseLong(matcher.group(i + 4))) * 1000;
    }
}
