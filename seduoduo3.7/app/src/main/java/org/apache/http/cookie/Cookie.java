package org.apache.http.cookie;

import java.util.Date;
import org.apache.http.annotation.Obsolete;

/* loaded from: classes3.dex */
public interface Cookie {
    /* renamed from: A */
    boolean mo898A();

    /* renamed from: F */
    String mo897F();

    /* renamed from: a */
    boolean mo884a(Date date);

    @Obsolete
    /* renamed from: c */
    int[] mo881c();

    /* renamed from: d */
    String mo888d();

    /* renamed from: e */
    Date mo887e();

    String getName();

    String getValue();

    @Obsolete
    int getVersion();
}
