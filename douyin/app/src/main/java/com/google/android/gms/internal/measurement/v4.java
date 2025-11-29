package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class v4 {

    /* renamed from: a  reason: collision with root package name */
    private static final v4 f6343a = new y4();

    /* renamed from: b  reason: collision with root package name */
    private static final v4 f6344b = new w4();

    private v4() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v4 a() {
        return f6343a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v4 b() {
        return f6344b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> List<L> a(Object obj, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> void a(Object obj, Object obj2, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(Object obj, long j);
}
