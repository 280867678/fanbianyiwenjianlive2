package tencent.p488p;

import android.content.ClipData;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import tencent.p458o0.ContentInfoCompat;
import tencent.p458o0.ViewCompat;
import tencent.p520q0.AbstractC4423c;
import tencent.p520q0.InputContentInfoCompat;

/* renamed from: tencent.p.k */
/* loaded from: classes.dex */
public class AppCompatReceiveContentHelper implements AbstractC4423c {

    /* renamed from: a */
    public final /* synthetic */ View f16729a;

    public AppCompatReceiveContentHelper(View view) {
        this.f16729a = view;
    }

    /* renamed from: a */
    public boolean m5175a(InputContentInfoCompat dVar, int i, Bundle bundle) {
        if ((i & 1) != 0) {
            try {
                ((InputContentInfoCompat.C4424a) dVar.f17541a).m4807b();
                InputContentInfo inputContentInfo = (InputContentInfo) ((InputContentInfoCompat.C4424a) dVar.f17541a).m4808a();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e) {
                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ContentInfoCompat.C3598a aVar = new ContentInfoCompat.C3598a(new ClipData(((InputContentInfoCompat.C4424a) dVar.f17541a).f17542a.getDescription(), new ClipData.Item(((InputContentInfoCompat.C4424a) dVar.f17541a).f17542a.getContentUri())), 2);
        aVar.f15266d = ((InputContentInfoCompat.C4424a) dVar.f17541a).f17542a.getLinkUri();
        aVar.f15267e = bundle;
        return ViewCompat.m6527l(this.f16729a, new ContentInfoCompat(aVar)) == null;
    }
}
