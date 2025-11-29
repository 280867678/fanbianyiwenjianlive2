package tencent.p075bo;

import android.widget.TextView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bo.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1130c implements LabelsView.AbstractC0282b {

    /* renamed from: a */
    public static final /* synthetic */ C1130c f6128a = new C1130c();

    @Override // com.donkingliang.labels.LabelsView.AbstractC0282b
    /* renamed from: a */
    public final CharSequence mo513a(TextView textView, int i, Object obj) {
        return C5964j.m2149i("#", ((XiaoHuangShuVideo) obj).getTopic_title());
    }
}
