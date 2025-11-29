package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.AttachPopupView;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.ActivityMoreListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/dialog/view/ActivityMoreView;", "Lcom/lxj/xpopup/core/AttachPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "activityMoreListener", "Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;", "getActivityMoreListener", "()Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;", "setActivityMoreListener", "(Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;)V", "getImplLayoutId", "", "init", "", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityMoreView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final ActivityMoreListener getActivityMoreListener() {
        return this.activityMoreListener;
    }

    public final void setActivityMoreListener(@Nullable ActivityMoreListener activityMoreListener) {
        this.activityMoreListener = activityMoreListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_activity_more;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        String str;
        super.init();
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_des)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ActivityMoreView$init$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityMoreListener activityMoreListener = ActivityMoreView.this.getActivityMoreListener();
                if (activityMoreListener != null) {
                    activityMoreListener.playDes();
                }
                ActivityMoreView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_past_activity)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ActivityMoreView$init$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityMoreListener activityMoreListener = ActivityMoreView.this.getActivityMoreListener();
                if (activityMoreListener != null) {
                    activityMoreListener.pastActivity();
                }
                ActivityMoreView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_my_invest)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ActivityMoreView$init$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityMoreListener activityMoreListener = ActivityMoreView.this.getActivityMoreListener();
                if (activityMoreListener != null) {
                    activityMoreListener.myInvest();
                }
                ActivityMoreView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_session_definition)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ActivityMoreView$init$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityMoreListener activityMoreListener = ActivityMoreView.this.getActivityMoreListener();
                if (activityMoreListener != null) {
                    activityMoreListener.sessionDefinition();
                }
                ActivityMoreView.this.dismiss();
            }
        });
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand == null || (str = sessionBrand.getActField()) == null) {
            str = "";
        }
        boolean z = !TextUtils.isEmpty(str);
        TextView tv_session_definition = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_session_definition);
        Intrinsics.checkNotNullExpressionValue(tv_session_definition, "tv_session_definition");
        int i = 0;
        tv_session_definition.setVisibility(z ? 0 : 8);
        View view_session_definition = _$_findCachedViewById(C4417R.C4422id.view_session_definition);
        Intrinsics.checkNotNullExpressionValue(view_session_definition, "view_session_definition");
        if (!z) {
            i = 8;
        }
        view_session_definition.setVisibility(i);
    }
}
