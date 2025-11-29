package org.eclipse.jetty.util;

import com.xiaomi.mipush.sdk.C16737c;
import java.net.URI;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* renamed from: org.eclipse.jetty.util.q */
/* loaded from: classes.dex */
public abstract class AbstractC20965q {
    /* renamed from: a */
    public abstract void m3022a(URI uri) throws Exception;

    /* renamed from: a */
    public void m3021a(Pattern pattern, URI[] uriArr, boolean z) throws Exception {
        if (uriArr != null) {
            String[] split = pattern == null ? null : pattern.pattern().split(C16737c.f52602r);
            ArrayList<Pattern> arrayList = new ArrayList();
            for (int i = 0; split != null && i < split.length; i++) {
                arrayList.add(Pattern.compile(split[i]));
            }
            if (arrayList.isEmpty()) {
                arrayList.add(pattern);
            }
            if (arrayList.isEmpty()) {
                m3020b(null, uriArr, z);
                return;
            }
            for (Pattern pattern2 : arrayList) {
                m3020b(pattern2, uriArr, z);
            }
        }
    }

    /* renamed from: b */
    public void m3020b(Pattern pattern, URI[] uriArr, boolean z) throws Exception {
        for (int i = 0; i < uriArr.length; i++) {
            String uri = uriArr[i].toString();
            if ((pattern == null && z) || (pattern != null && pattern.matcher(uri).matches())) {
                m3022a(uriArr[i]);
            }
        }
    }
}
