package com.seven.movie.uploadfilm.mvp.p111ui.activity;

import android.view.View;
import com.seven.movie.common.utils.StartActivityUtils;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m104d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsActivity$showSystemDialog$1 */
/* loaded from: classes5.dex */
public final class UploadTipsActivity$showSystemDialog$1 implements View.OnClickListener {
    public static final UploadTipsActivity$showSystemDialog$1 INSTANCE = new UploadTipsActivity$showSystemDialog$1();

    UploadTipsActivity$showSystemDialog$1() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StartActivityUtils.promotionVIPBuy();
    }
}
