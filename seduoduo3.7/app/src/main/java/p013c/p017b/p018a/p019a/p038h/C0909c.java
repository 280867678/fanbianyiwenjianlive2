package p013c.p017b.p018a.p019a.p038h;

import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.offline.DownloadManager;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.h.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0909c implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C0909c f6798a = new C0909c();

    private /* synthetic */ C0909c() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return DownloadManager.InternalHandler.m28392a((Download) obj, (Download) obj2);
    }
}
