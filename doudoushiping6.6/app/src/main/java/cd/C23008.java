package cd;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;

/* renamed from: cd.̗̙̙̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C23008 {

    /* renamed from: ̙̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private final AbstractC23016 f69730;

    public C23008(@AbstractC22905 Uri uri, @AbstractC22905 ClipDescription clipDescription, @AbstractC22926 Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f69730 = new C23007(uri, clipDescription, uri2);
        } else {
            this.f69730 = new C23020(uri, clipDescription, uri2);
        }
    }

    private C23008(@AbstractC22905 AbstractC23016 r1) {
        this.f69730 = r1;
    }

    @AbstractC22905
    public Uri getContentUri() {
        return this.f69730.getContentUri();
    }

    @AbstractC22905
    public ClipDescription getDescription() {
        return this.f69730.getDescription();
    }

    @AbstractC22926
    public Uri getLinkUri() {
        return this.f69730.getLinkUri();
    }

    @AbstractC22926
    /* renamed from: ̖̙ */
    public static C23008 m68709(@AbstractC22926 Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C23008(new C23007(obj));
        }
        return null;
    }

    @AbstractC22926
    public Object unwrap() {
        return this.f69730.mo73450();
    }

    public void requestPermission() {
        this.f69730.requestPermission();
    }

    public void releasePermission() {
        this.f69730.releasePermission();
    }
}
