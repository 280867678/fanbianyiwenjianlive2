package tencent.p413mh;

import android.widget.TextView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWord;

/* compiled from: lambda */
/* renamed from: tencent.mh.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C3255m implements LabelsView.AbstractC0282b {

    /* renamed from: a */
    public static final /* synthetic */ C3255m f13873a = new C3255m();

    @Override // com.donkingliang.labels.LabelsView.AbstractC0282b
    /* renamed from: a */
    public final CharSequence mo513a(TextView textView, int i, Object obj) {
        int i2 = C3259s.f13879o0;
        return ((LSJHotWord) obj).getHotTitle();
    }
}
