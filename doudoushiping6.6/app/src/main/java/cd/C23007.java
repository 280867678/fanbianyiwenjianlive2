package cd;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

@AbstractC22935(25)
/* renamed from: cd.̗̙̙̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C23007 implements AbstractC23016 {
    @AbstractC22905

    /* renamed from: ̖̗̙̙̙̙  reason: not valid java name and contains not printable characters */
    final InputContentInfo f69729;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C23007(@AbstractC22905 Object obj) {
        this.f69729 = (InputContentInfo) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C23007(@AbstractC22905 Uri uri, @AbstractC22905 ClipDescription clipDescription, @AbstractC22926 Uri uri2) {
        this.f69729 = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // cd.AbstractC23016
    @AbstractC22905
    public Uri getContentUri() {
        return this.f69729.getContentUri();
    }

    @Override // cd.AbstractC23016
    @AbstractC22905
    public ClipDescription getDescription() {
        return this.f69729.getDescription();
    }

    @Override // cd.AbstractC23016
    @AbstractC22926
    public Uri getLinkUri() {
        return this.f69729.getLinkUri();
    }

    @Override // cd.AbstractC23016
    @AbstractC22926
    /* renamed from: ̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    public Object mo73450() {
        return this.f69729;
    }

    @Override // cd.AbstractC23016
    public void requestPermission() {
        this.f69729.requestPermission();
    }

    @Override // cd.AbstractC23016
    public void releasePermission() {
        this.f69729.releasePermission();
    }
}
