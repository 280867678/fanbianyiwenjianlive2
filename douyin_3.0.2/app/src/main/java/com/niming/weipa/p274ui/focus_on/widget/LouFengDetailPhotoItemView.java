package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.C4800R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengDetailPhotoItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LouFengDetailPhotoItemView;", "Lcom/niming/framework/base/BaseView;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.LouFengDetailPhotoItemView */
/* loaded from: classes2.dex */
public final class LouFengDetailPhotoItemView extends BaseView<String> {

    /* renamed from: a */
    private HashMap f27646a;

    /* renamed from: a */
    public View m8118a(int i) {
        if (this.f27646a == null) {
            this.f27646a = new HashMap();
        }
        View view = (View) this.f27646a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27646a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8119a() {
        HashMap hashMap = this.f27646a;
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
        GlideApp.m9644c(this.context).mo9425b((String) this.data).mo9563a((int) R.drawable.shape_blue_thin_r5).m25366a((ImageView) m8118a(C4800R.C4802id.ivCover));
    }
}
