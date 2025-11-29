package tencent.p761xo;

import android.widget.TextView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;

/* compiled from: lambda */
/* renamed from: tencent.xo.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C6824a implements LabelsView.AbstractC0282b {

    /* renamed from: a */
    public static final /* synthetic */ C6824a f25551a = new C6824a();

    @Override // com.donkingliang.labels.LabelsView.AbstractC0282b
    /* renamed from: a */
    public final CharSequence mo513a(TextView textView, int i, Object obj) {
        int i2 = YaBoSearchFragment.f25563p0;
        return ((YaBoHotWord) obj).getTitle();
    }
}
