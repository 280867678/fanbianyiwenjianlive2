package kotlin.p508j;

import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\b¨\u0006\u0004"}, m10020e = {"exitProcess", "", "status", "", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "ProcessKt")
/* renamed from: kotlin.j.a */
/* loaded from: classes.dex */
public final class C19514a {
    @AbstractC19477f
    /* renamed from: a */
    private static final Void m10799a(int i) {
        System.exit(i);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
