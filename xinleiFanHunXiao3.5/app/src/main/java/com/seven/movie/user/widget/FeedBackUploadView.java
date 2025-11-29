package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonres.widget.SelectPicOrVideoView;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.user.C5753R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/user/widget/FeedBackUploadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mPhoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "changeVideoCover", "", "videoCoverPath", "", "getPostfile", "", "Lcom/seven/movie/commonres/entity/PostFile;", "initPhoneMedia", "initView", "setExampleHeaderView", "setMaxSelectNum", "maxNum", "", "setPhoneMedia", "phoneMedia", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackUploadView extends LinearLayout {
    private HashMap _$_findViewCache;
    private PhoneMedia mPhoneMedia;
    @NotNull
    public View view;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBackUploadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPhoneMedia = new PhoneMedia();
        initView();
    }

    public /* synthetic */ FeedBackUploadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final View getView() {
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        return view;
    }

    public final void setView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.widget_feed_back_upload_view, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "LayoutInflater.from(cont…k_upload_view,null,false)");
        this.view = inflate;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        view.setLayoutParams(layoutParams);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        addView(view2);
        setMaxSelectNum(6);
        initPhoneMedia();
    }

    private final void initPhoneMedia() {
        UploadTokenFeedBackResponse uploadConfig = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
        int i = 0;
        this.mPhoneMedia.setMaxDuration(uploadConfig != null ? uploadConfig.getUploadMaxDuration() : 0);
        this.mPhoneMedia.setMinDuration(uploadConfig != null ? uploadConfig.getUploadMinDuration() : 0);
        PhoneMedia phoneMedia = this.mPhoneMedia;
        if (uploadConfig != null) {
            i = uploadConfig.getUploadMaxSize();
        }
        phoneMedia.setFileMaxSize(i);
        ((SelectPicOrVideoView) _$_findCachedViewById(C5753R.C5758id.sv_select)).setPhoneMedia(this.mPhoneMedia);
    }

    public final void setPhoneMedia(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        this.mPhoneMedia = phoneMedia;
        ((SelectPicOrVideoView) _$_findCachedViewById(C5753R.C5758id.sv_select)).setPhoneMedia(this.mPhoneMedia);
    }

    @Nullable
    public final List<PostFile> getPostfile() {
        return ((SelectPicOrVideoView) _$_findCachedViewById(C5753R.C5758id.sv_select)).getPostFile();
    }

    public final void setMaxSelectNum(int i) {
        ((SelectPicOrVideoView) _$_findCachedViewById(C5753R.C5758id.sv_select)).setMaxSelectNum(i);
    }

    public final void changeVideoCover(@Nullable String str) {
        ((SelectPicOrVideoView) _$_findCachedViewById(C5753R.C5758id.sv_select)).changeVideoCover(str);
    }

    public final void setExampleHeaderView() {
        ((SelectPicOrVideoView) _$_findCachedViewById(C5753R.C5758id.sv_select)).setExampleHeaderView();
    }
}
