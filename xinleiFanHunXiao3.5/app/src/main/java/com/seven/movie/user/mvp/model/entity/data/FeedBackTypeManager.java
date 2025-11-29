package com.seven.movie.user.mvp.model.entity.data;

import android.content.Context;
import android.widget.FrameLayout;
import com.seven.movie.user.mvp.model.listener.FeedBackTypeListener;
import com.seven.movie.user.mvp.model.listener.RefreshSubmitListener;
import com.seven.movie.user.widget.FeedBackMovie;
import com.seven.movie.user.widget.FeedBackRechargeView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\u0018\u0010*\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010,\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010-\u001a\u0004\u0018\u00010\tJ\u0006\u0010.\u001a\u00020\u0005J\b\u0010/\u001a\u000200H\u0016J\u000e\u00101\u001a\u00020+2\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020\tR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'¨\u00066"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;", "Lcom/seven/movie/user/mvp/model/listener/FeedBackTypeListener;", "frameLayout", "Landroid/widget/FrameLayout;", "status", "", "context", "Landroid/content/Context;", "mOrderId", "", "mRechargeId", "(Landroid/widget/FrameLayout;ILandroid/content/Context;Ljava/lang/String;I)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "feedBackMovie", "Lcom/seven/movie/user/widget/FeedBackMovie;", "getFeedBackMovie", "()Lcom/seven/movie/user/widget/FeedBackMovie;", "setFeedBackMovie", "(Lcom/seven/movie/user/widget/FeedBackMovie;)V", "feedBackRechargeView", "Lcom/seven/movie/user/widget/FeedBackRechargeView;", "getFeedBackRechargeView", "()Lcom/seven/movie/user/widget/FeedBackRechargeView;", "setFeedBackRechargeView", "(Lcom/seven/movie/user/widget/FeedBackRechargeView;)V", "getFrameLayout", "()Landroid/widget/FrameLayout;", "setFrameLayout", "(Landroid/widget/FrameLayout;)V", "getMOrderId", "()Ljava/lang/String;", "setMOrderId", "(Ljava/lang/String;)V", "getMRechargeId", "()I", "setMRechargeId", "(I)V", "getStatus", "setStatus", "addViewMovie", "", "addViewRecharge", "getOrderId", "getQaCfId", "isSubmit", "", "refreshSubmit", "submitListener", "Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;", "setOrderId", "id", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackTypeManager implements FeedBackTypeListener {
    @Nullable
    private Context context;
    @Nullable
    private FeedBackMovie feedBackMovie;
    @Nullable
    private FeedBackRechargeView feedBackRechargeView;
    @Nullable
    private FrameLayout frameLayout;
    @NotNull
    private String mOrderId;
    private int mRechargeId;
    private int status;

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @Nullable
    public final FrameLayout getFrameLayout() {
        return this.frameLayout;
    }

    public final void setFrameLayout(@Nullable FrameLayout frameLayout) {
        this.frameLayout = frameLayout;
    }

    @Nullable
    public final Context getContext() {
        return this.context;
    }

    public final void setContext(@Nullable Context context) {
        this.context = context;
    }

    @Nullable
    public final FeedBackRechargeView getFeedBackRechargeView() {
        return this.feedBackRechargeView;
    }

    public final void setFeedBackRechargeView(@Nullable FeedBackRechargeView feedBackRechargeView) {
        this.feedBackRechargeView = feedBackRechargeView;
    }

    @Nullable
    public final FeedBackMovie getFeedBackMovie() {
        return this.feedBackMovie;
    }

    public final void setFeedBackMovie(@Nullable FeedBackMovie feedBackMovie) {
        this.feedBackMovie = feedBackMovie;
    }

    @NotNull
    public final String getMOrderId() {
        return this.mOrderId;
    }

    public final void setMOrderId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mOrderId = str;
    }

    public final int getMRechargeId() {
        return this.mRechargeId;
    }

    public final void setMRechargeId(int i) {
        this.mRechargeId = i;
    }

    public /* synthetic */ FeedBackTypeManager(FrameLayout frameLayout, int i, Context context, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(frameLayout, i, context, (i3 & 8) != 0 ? "" : str, (i3 & 16) != 0 ? 0 : i2);
    }

    public FeedBackTypeManager(@NotNull FrameLayout frameLayout, int i, @NotNull Context context, @NotNull String mOrderId, int i2) {
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mOrderId, "mOrderId");
        this.mOrderId = "";
        this.status = i;
        this.frameLayout = frameLayout;
        this.mOrderId = mOrderId;
        this.mRechargeId = i2;
        if (i == 4 || i == 9) {
            addViewRecharge(context, i);
        } else if (i != 10) {
            addViewMovie(context, i);
        }
    }

    public final void setOrderId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        FeedBackRechargeView feedBackRechargeView = this.feedBackRechargeView;
        if (feedBackRechargeView != null) {
            feedBackRechargeView.setOrderId(id);
        }
    }

    @Nullable
    public final String getOrderId() {
        FeedBackRechargeView feedBackRechargeView = this.feedBackRechargeView;
        if (feedBackRechargeView != null) {
            return feedBackRechargeView.getOrderId();
        }
        return null;
    }

    private final void addViewMovie(Context context, int i) {
        this.feedBackMovie = new FeedBackMovie(context, null, 2, null);
        FeedBackMovie feedBackMovie = this.feedBackMovie;
        if (feedBackMovie != null) {
            feedBackMovie.initQuestionDataStatus(i);
        }
        FeedBackMovie feedBackMovie2 = this.feedBackMovie;
        if (feedBackMovie2 != null) {
            feedBackMovie2.initQuestionData(i);
        }
        FrameLayout frameLayout = this.frameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.feedBackMovie);
        }
    }

    private final void addViewRecharge(Context context, int i) {
        this.feedBackRechargeView = new FeedBackRechargeView(context, this.mOrderId, this.mRechargeId, null, 8, null);
        FeedBackRechargeView feedBackRechargeView = this.feedBackRechargeView;
        if (feedBackRechargeView != null) {
            feedBackRechargeView.setmStatus(i);
        }
        FrameLayout frameLayout = this.frameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.feedBackRechargeView);
        }
    }

    @Override // com.seven.movie.user.mvp.model.listener.FeedBackTypeListener
    public boolean isSubmit() {
        int i = this.status;
        if (i == 4 || i == 9) {
            FeedBackRechargeView feedBackRechargeView = this.feedBackRechargeView;
            if (feedBackRechargeView != null) {
                return feedBackRechargeView.isSubmit();
            }
            return false;
        } else if (i == 10) {
            return true;
        } else {
            FeedBackMovie feedBackMovie = this.feedBackMovie;
            if (feedBackMovie != null) {
                return feedBackMovie.isSubmit();
            }
            return false;
        }
    }

    public final int getQaCfId() {
        FeedBackMovie feedBackMovie;
        int i = this.status;
        if (i == 4 || i == 9) {
            FeedBackRechargeView feedBackRechargeView = this.feedBackRechargeView;
            if (feedBackRechargeView != null) {
                return feedBackRechargeView.getQaCfId();
            }
            return 0;
        } else if (i == 10 || (feedBackMovie = this.feedBackMovie) == null) {
            return 0;
        } else {
            return feedBackMovie.getQaCfId();
        }
    }

    public final void refreshSubmit(@NotNull RefreshSubmitListener submitListener) {
        FeedBackMovie feedBackMovie;
        Intrinsics.checkNotNullParameter(submitListener, "submitListener");
        int i = this.status;
        if (i == 4 || i == 9) {
            FeedBackRechargeView feedBackRechargeView = this.feedBackRechargeView;
            if (feedBackRechargeView != null) {
                feedBackRechargeView.refreshSubmit(submitListener);
            }
        } else if (i != 10 && (feedBackMovie = this.feedBackMovie) != null) {
            feedBackMovie.refreshSubmit(submitListener);
        }
    }
}
