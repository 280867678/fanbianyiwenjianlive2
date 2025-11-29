package p067e.p157g.p158a.p161t;

import android.content.Context;

/* renamed from: e.g.a.t.d */
/* loaded from: classes.dex */
public class SourceInfoStorageFactory {
    /* renamed from: a */
    public static SourceInfoStorage m8850a(Context context) {
        return new DatabaseSourceInfoStorage(context);
    }

    /* renamed from: a */
    public static SourceInfoStorage m8851a() {
        return new NoSourceInfoStorage();
    }
}
