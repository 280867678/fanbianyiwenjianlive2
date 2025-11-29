package com.kwai.filedownloader;

import android.os.Handler;
import android.util.SparseArray;
import java.util.List;

/* loaded from: classes6.dex */
final class ab implements w {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<Handler> f3837a = new SparseArray<>();

    private static void a(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    private static void b(Handler handler) {
        handler.sendEmptyMessage(3);
    }

    @Override // com.kwai.filedownloader.w
    public final void a() {
        for (int i = 0; i < this.f3837a.size(); i++) {
            a(this.f3837a.get(this.f3837a.keyAt(i)));
        }
    }

    @Override // com.kwai.filedownloader.w
    public final void a(List<Integer> list) {
        for (Integer num : list) {
            b(this.f3837a.get(num.intValue()));
        }
    }

    @Override // com.kwai.filedownloader.w
    public final boolean a(int i) {
        return this.f3837a.get(i) != null;
    }

    @Override // com.kwai.filedownloader.w
    public final int b() {
        return this.f3837a.size();
    }
}
