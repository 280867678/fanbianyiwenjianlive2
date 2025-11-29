package cd;

import android.content.ClipDescription;
import android.net.Uri;

/* renamed from: cd.̗̙̙̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C23020 implements AbstractC23016 {
    @AbstractC22905

    /* renamed from: ̖̗̙̙̙̗  reason: not valid java name and contains not printable characters */
    private final ClipDescription f69731;
    @AbstractC22905

    /* renamed from: ̖̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    private final Uri f69732;
    @AbstractC22926

    /* renamed from: ̙̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    private final Uri f69733;

    @Override // cd.AbstractC23016
    public void releasePermission() {
    }

    @Override // cd.AbstractC23016
    public void requestPermission() {
    }

    @Override // cd.AbstractC23016
    @AbstractC22926
    /* renamed from: ̙̙̙̖̖ */
    public Object mo73450() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C23020(@AbstractC22905 Uri uri, @AbstractC22905 ClipDescription clipDescription, @AbstractC22926 Uri uri2) {
        this.f69732 = uri;
        this.f69731 = clipDescription;
        this.f69733 = uri2;
    }

    @Override // cd.AbstractC23016
    @AbstractC22905
    public Uri getContentUri() {
        return this.f69732;
    }

    @Override // cd.AbstractC23016
    @AbstractC22905
    public ClipDescription getDescription() {
        return this.f69731;
    }

    @Override // cd.AbstractC23016
    @AbstractC22926
    public Uri getLinkUri() {
        return this.f69733;
    }
}
