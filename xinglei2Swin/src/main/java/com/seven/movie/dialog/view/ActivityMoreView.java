package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.AttachPopupView;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.ActivityMoreListener;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/dialog/view/ActivityMoreView;", "Lcom/lxj/xpopup/core/AttachPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "activityMoreListener", "Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;", "getActivityMoreListener", "()Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;", "setActivityMoreListener", "(Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;)V", "getImplLayoutId", "", "init", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ActivityMoreView extends AttachPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private ActivityMoreListener activityMoreListener;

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

    public ActivityMoreView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    @Nullable
    public final ActivityMoreListener getActivityMoreListener() {
        return this.activityMoreListener;
    }

    public final void setActivityMoreListener(@Nullable ActivityMoreListener activityMoreListener) {
        this.activityMoreListener = activityMoreListener;
    }

    protected int getImplLayoutId() {
        return R.layout.m_activity_more;
    }

    protected void init() {
        CharSequence actField;
        int isEmpty;
        TextView textView;
        int i;
        View _$_findCachedViewById;
        super.init();
        ((TextView) _$_findCachedViewById(R.id.tv_des)).setOnClickListener(new ActivityMoreView$init$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_past_activity)).setOnClickListener(new ActivityMoreView$init$2(this));
        ((TextView) _$_findCachedViewById(R.id.tv_my_invest)).setOnClickListener(new ActivityMoreView$init$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_session_definition)).setOnClickListener(new ActivityMoreView$init$4(this));
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            actField = sessionBrand.getActField();
            if (actField != null) {
                isEmpty = TextUtils.isEmpty(actField) ^ 1;
                textView = (TextView) _$_findCachedViewById(R.id.tv_session_definition);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_session_definition");
                i = 0;
                textView.setVisibility(isEmpty == 0 ? 0 : 8);
                _$_findCachedViewById = _$_findCachedViewById(R.id.view_session_definition);
                Intrinsics.checkNotNullExpressionValue(_$_findCachedViewById, "view_session_definition");
                if (isEmpty != 0) {
                    i = 8;
                }
                _$_findCachedViewById.setVisibility(i);
            }
        }
        actField = "";
        isEmpty = TextUtils.isEmpty(actField) ^ 1;
        textView = (TextView) _$_findCachedViewById(R.id.tv_session_definition);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_session_definition");
        i = 0;
        if (isEmpty == 0) {
        }
        textView.setVisibility(isEmpty == 0 ? 0 : 8);
        _$_findCachedViewById = _$_findCachedViewById(R.id.view_session_definition);
        Intrinsics.checkNotNullExpressionValue(_$_findCachedViewById, "view_session_definition");
        if (isEmpty != 0) {
            i = 8;
        }
        _$_findCachedViewById.setVisibility(i);
    }
}
