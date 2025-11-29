package com.niming.weipa.p274ui.focus_on.interfac;

import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrivatePhotoDialogOption.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "", "onDisMiss", "", "onLikeClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onPhotosBuy", "privateView", "dialogFragment", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.b.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface PrivatePhotoDialogOption {
    void onDisMiss();

    void onLikeClick(@NotNull PrivatePhotoPopupView privatePhotoPopupView);

    void onPhotosBuy(@NotNull PrivatePhotoPopupView privatePhotoPopupView, @NotNull PrivatePhotoDialogFragment privatePhotoDialogFragment);
}
