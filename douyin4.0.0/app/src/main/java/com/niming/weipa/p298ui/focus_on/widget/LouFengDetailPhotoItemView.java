package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.niming.framework.base.BaseView;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengDetailPhotoItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LouFengDetailPhotoItemView;", "Lcom/niming/framework/base/BaseView;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.LouFengDetailPhotoItemView */
/* loaded from: classes2.dex */
public final class LouFengDetailPhotoItemView extends BaseView<String> {

    /* renamed from: a */
    private HashMap f30408a;

    /* renamed from: a */
    public View m9535a(int i) {
        if (this.f30408a == null) {
            this.f30408a = new HashMap();
        }
        View view = (View) this.f30408a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30408a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9536a() {
        HashMap hashMap = this.f30408a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_loufeng_detail_photo;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LouFengDetailPhotoItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        GlideApp.m12024c(this.context).mo11805b((String) this.data).mo11943a((int) R.drawable.shape_blue_thin_r5).m28499a((ImageView) m9535a(C5205R.C5207id.ivCover));
    }
}
