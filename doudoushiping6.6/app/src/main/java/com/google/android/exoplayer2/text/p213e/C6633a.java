package com.google.android.exoplayer2.text.p213e;

import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6826l;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.e.a */
/* loaded from: classes4.dex */
public final class C6633a extends AbstractC6625c {

    /* renamed from: a */
    private static final String f21465a = "SubripDecoder";

    /* renamed from: b */
    private static final String f21466b = "(?:(\\d+):)?(\\d+):(\\d+),(\\d+)";

    /* renamed from: c */
    private static final Pattern f21467c = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");

    /* renamed from: d */
    private final StringBuilder f21468d = new StringBuilder();

    public C6633a() {
        super(f21465a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6634b mo48463a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        C6826l lVar = new C6826l();
        C6836r rVar = new C6836r(bArr, i);
        while (true) {
            String E = rVar.m47608E();
            if (E == null) {
                break;
            } else if (E.length() != 0) {
                try {
                    Integer.parseInt(E);
                    String E2 = rVar.m47608E();
                    if (E2 == null) {
                        Log.w(f21465a, "Unexpected end");
                        break;
                    }
                    Matcher matcher = f21467c.matcher(E2);
                    if (matcher.matches()) {
                        boolean z2 = true;
                        lVar.m47659a(m48611a(matcher, 1));
                        if (!TextUtils.isEmpty(matcher.group(6))) {
                            lVar.m47659a(m48611a(matcher, 6));
                        } else {
                            z2 = false;
                        }
                        this.f21468d.setLength(0);
                        while (true) {
                            String E3 = rVar.m47608E();
                            if (TextUtils.isEmpty(E3)) {
                                break;
                            }
                            if (this.f21468d.length() > 0) {
                                this.f21468d.append("<br>");
                            }
                            this.f21468d.append(E3.trim());
                        }
                        arrayList.add(new C6610b(Html.fromHtml(this.f21468d.toString())));
                        if (z2) {
                            arrayList.add(null);
                        }
                    } else {
                        Log.w(f21465a, "Skipping invalid timing: " + E2);
                    }
                } catch (NumberFormatException unused) {
                    Log.w(f21465a, "Skipping invalid index: " + E);
                }
            }
        }
        C6610b[] bVarArr = new C6610b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new C6634b(bVarArr, lVar.m47658b());
    }

    /* renamed from: a */
    private static long m48611a(Matcher matcher, int i) {
        return ((Long.parseLong(matcher.group(i + 1)) * 60 * 60 * 1000) + (Long.parseLong(matcher.group(i + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i + 3)) * 1000) + Long.parseLong(matcher.group(i + 4))) * 1000;
    }
}
