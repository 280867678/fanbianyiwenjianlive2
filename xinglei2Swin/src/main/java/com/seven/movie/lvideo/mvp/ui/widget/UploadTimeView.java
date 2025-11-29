package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001a\u001a\u00020\bJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0014J\u000e\u0010%\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0014J\u001e\u0010&\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ&\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020\"H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/UploadTimeView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "endHour", "", "endMinute", "endSecond", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setMPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "maxTime", "minTime", "onEndTimeClickListener", "Landroid/view/View$OnClickListener;", "onStartTimeClickListener", "startHour", "startMinute", "startSecond", "time", "getEndTime", "getHandleTime", "", "getStartTime", "initView", "", "setEnable", "enable", "", "setOnEndTimeOnClick", "onClickListener", "setOnStartTimeOnClick", "setTime", "showDialog", "timeView", "Landroid/widget/TextView;", "timeSelects", "", "Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "isStartTime", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadTimeView extends LinearLayout {
    private HashMap _$_findViewCache;
    private int endHour;
    private int endMinute;
    private int endSecond;
    @NotNull
    public PopupWindowService mPopupWindowService;
    private int maxTime;
    private int minTime;
    private OnClickListener onEndTimeClickListener;
    private OnClickListener onStartTimeClickListener;
    private int startHour;
    private int startMinute;
    private int startSecond;
    private int time;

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public UploadTimeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ UploadTimeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        return popupWindowService;
    }

    public final void setMPopupWindowService(@NotNull PopupWindowService popupWindowService) {
        Intrinsics.checkNotNullParameter(popupWindowService, "<set-?>");
        this.mPopupWindowService = popupWindowService;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_upload_time, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
        ((TextView) _$_findCachedViewById(R.id.tv_start_time)).setOnClickListener(new UploadTimeView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_end_time)).setOnClickListener(new UploadTimeView$initView$2(this));
    }

    public final void setOnStartTimeOnClick(@NotNull OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.onStartTimeClickListener = onClickListener;
    }

    public final void setOnEndTimeOnClick(@NotNull OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.onEndTimeClickListener = onClickListener;
    }

    public final void setEnable(boolean z) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_start_time);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_start_time");
        textView.setEnabled(z);
        textView = (TextView) _$_findCachedViewById(R.id.tv_end_time);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_end_time");
        textView.setEnabled(z);
        textView = (TextView) _$_findCachedViewById(R.id.tv_try_clip);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_try_clip");
        textView.setEnabled(z);
    }

    public final void setTime(int i, int i2, int i3) {
        this.time = i;
        this.minTime = i2;
        this.maxTime = i3;
    }

    private final void showDialog(TextView textView, List<TimeSelect> list, boolean z) {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        popupWindowService.timeSelectView(getContext(), list, new UploadTimeView$showDialog$1(this, textView, z));
    }

    public final int getStartTime() {
        return (((this.startHour * 60) * 60) + (this.startMinute * 60)) + this.startSecond;
    }

    public final int getEndTime() {
        return (((this.endHour * 60) * 60) + (this.endMinute * 60)) + this.endSecond;
    }

    private final String getHandleTime(int i) {
        if (i / 10 != 0) {
            return String.valueOf(i);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('0');
        stringBuilder.append(i);
        return stringBuilder.toString();
    }
}
