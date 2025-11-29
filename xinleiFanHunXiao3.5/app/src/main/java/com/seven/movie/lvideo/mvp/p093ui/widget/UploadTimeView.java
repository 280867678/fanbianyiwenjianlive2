package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.TimeSelectListener;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.data.TimeSelectDatahelper;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001a\u001a\u00020\bJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0014J\u000e\u0010%\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0014J\u001e\u0010&\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ&\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020\"H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/UploadTimeView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "endHour", "", "endMinute", "endSecond", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setMPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "maxTime", "minTime", "onEndTimeClickListener", "Landroid/view/View$OnClickListener;", "onStartTimeClickListener", "startHour", "startMinute", "startSecond", AopConstants.TIME_KEY, "getEndTime", "getHandleTime", "", "getStartTime", "initView", "", "setEnable", "enable", "", "setOnEndTimeOnClick", "onClickListener", "setOnStartTimeOnClick", "setTime", "showDialog", "timeView", "Landroid/widget/TextView;", "timeSelects", "", "Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "isStartTime", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.UploadTimeView */
/* loaded from: classes14.dex */
public final class UploadTimeView extends LinearLayout {
    private HashMap _$_findViewCache;
    private int endHour;
    private int endMinute;
    private int endSecond;
    @NotNull
    public PopupWindowService mPopupWindowService;
    private int maxTime;
    private int minTime;
    private View.OnClickListener onEndTimeClickListener;
    private View.OnClickListener onStartTimeClickListener;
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadTimeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ UploadTimeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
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
        View view = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.view_upload_time, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tv_start_time)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.UploadTimeView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i;
                int i2;
                View.OnClickListener onClickListener;
                ((TextView) UploadTimeView.this._$_findCachedViewById(C4717R.C4722id.tv_start_time)).setBackgroundResource(C4717R.C4721drawable.tv_upload_time_enable_bg);
                UploadTimeView uploadTimeView = UploadTimeView.this;
                TextView tv_start_time = (TextView) uploadTimeView._$_findCachedViewById(C4717R.C4722id.tv_start_time);
                Intrinsics.checkNotNullExpressionValue(tv_start_time, "tv_start_time");
                TimeSelectDatahelper timeSelectDatahelper = TimeSelectDatahelper.INSTANCE;
                i = UploadTimeView.this.time;
                i2 = UploadTimeView.this.minTime;
                List<TimeSelect> startTime = timeSelectDatahelper.getStartTime(0, i, i2);
                Intrinsics.checkNotNull(startTime);
                uploadTimeView.showDialog(tv_start_time, startTime, true);
                onClickListener = UploadTimeView.this.onStartTimeClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view2);
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tv_end_time)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.UploadTimeView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i;
                int i2;
                int i3;
                View.OnClickListener onClickListener;
                ((TextView) UploadTimeView.this._$_findCachedViewById(C4717R.C4722id.tv_end_time)).setBackgroundResource(C4717R.C4721drawable.tv_upload_time_enable_bg);
                UploadTimeView uploadTimeView = UploadTimeView.this;
                TextView tv_end_time = (TextView) uploadTimeView._$_findCachedViewById(C4717R.C4722id.tv_end_time);
                Intrinsics.checkNotNullExpressionValue(tv_end_time, "tv_end_time");
                TimeSelectDatahelper timeSelectDatahelper = TimeSelectDatahelper.INSTANCE;
                int startTime = UploadTimeView.this.getStartTime();
                i = UploadTimeView.this.time;
                i2 = UploadTimeView.this.minTime;
                i3 = UploadTimeView.this.maxTime;
                List<TimeSelect> endTime = timeSelectDatahelper.getEndTime(startTime, i, i2, i3);
                Intrinsics.checkNotNull(endTime);
                uploadTimeView.showDialog(tv_end_time, endTime, false);
                onClickListener = UploadTimeView.this.onEndTimeClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view2);
                }
            }
        });
    }

    public final void setOnStartTimeOnClick(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.onStartTimeClickListener = onClickListener;
    }

    public final void setOnEndTimeOnClick(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.onEndTimeClickListener = onClickListener;
    }

    public final void setEnable(boolean z) {
        TextView tv_start_time = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_start_time);
        Intrinsics.checkNotNullExpressionValue(tv_start_time, "tv_start_time");
        tv_start_time.setEnabled(z);
        TextView tv_end_time = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_end_time);
        Intrinsics.checkNotNullExpressionValue(tv_end_time, "tv_end_time");
        tv_end_time.setEnabled(z);
        TextView tv_try_clip = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_try_clip);
        Intrinsics.checkNotNullExpressionValue(tv_try_clip, "tv_try_clip");
        tv_try_clip.setEnabled(z);
    }

    public final void setTime(int i, int i2, int i3) {
        this.time = i;
        this.minTime = i2;
        this.maxTime = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDialog(final TextView textView, List<TimeSelect> list, final boolean z) {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        popupWindowService.timeSelectView(getContext(), list, new TimeSelectListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.UploadTimeView$showDialog$1
            @Override // com.seven.movie.commonservice.dialog.service.TimeSelectListener
            public void getTimer(int i, int i2, int i3) {
                String handleTime;
                String handleTime2;
                String handleTime3;
                String handleTime4;
                String handleTime5;
                if (i != 0) {
                    TextView textView2 = textView;
                    StringBuilder sb = new StringBuilder();
                    handleTime3 = UploadTimeView.this.getHandleTime(i);
                    sb.append(handleTime3);
                    sb.append(':');
                    handleTime4 = UploadTimeView.this.getHandleTime(i2);
                    sb.append(handleTime4);
                    sb.append(':');
                    handleTime5 = UploadTimeView.this.getHandleTime(i3);
                    sb.append(handleTime5);
                    textView2.setText(sb.toString());
                } else {
                    TextView textView3 = textView;
                    StringBuilder sb2 = new StringBuilder();
                    handleTime = UploadTimeView.this.getHandleTime(i2);
                    sb2.append(handleTime);
                    sb2.append(':');
                    handleTime2 = UploadTimeView.this.getHandleTime(i3);
                    sb2.append(handleTime2);
                    textView3.setText(sb2.toString());
                }
                if (z) {
                    ((TextView) UploadTimeView.this._$_findCachedViewById(C4717R.C4722id.tv_start_time)).setBackgroundResource(C4717R.C4721drawable.tv_upload_time_bg);
                    UploadTimeView.this.startHour = i;
                    UploadTimeView.this.startMinute = i2;
                    UploadTimeView.this.startSecond = i3;
                    return;
                }
                ((TextView) UploadTimeView.this._$_findCachedViewById(C4717R.C4722id.tv_end_time)).setBackgroundResource(C4717R.C4721drawable.tv_upload_time_bg);
                UploadTimeView.this.endHour = i;
                UploadTimeView.this.endMinute = i2;
                UploadTimeView.this.endSecond = i3;
            }

            @Override // com.seven.movie.commonservice.dialog.service.TimeSelectListener
            public void cancel() {
                if (z) {
                    ((TextView) UploadTimeView.this._$_findCachedViewById(C4717R.C4722id.tv_start_time)).setBackgroundResource(C4717R.C4721drawable.tv_upload_time_bg);
                } else {
                    ((TextView) UploadTimeView.this._$_findCachedViewById(C4717R.C4722id.tv_end_time)).setBackgroundResource(C4717R.C4721drawable.tv_upload_time_bg);
                }
            }
        });
    }

    public final int getStartTime() {
        return (this.startHour * 60 * 60) + (this.startMinute * 60) + this.startSecond;
    }

    public final int getEndTime() {
        return (this.endHour * 60 * 60) + (this.endMinute * 60) + this.endSecond;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getHandleTime(int i) {
        if (i / 10 != 0) {
            return String.valueOf(i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('0');
        sb.append(i);
        return sb.toString();
    }
}
