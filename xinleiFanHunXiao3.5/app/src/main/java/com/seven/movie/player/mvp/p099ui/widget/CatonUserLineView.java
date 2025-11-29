package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/CatonUserLineView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onClickCallback", "Lcom/seven/movie/player/mvp/ui/widget/CatonUserLineView$IOnClickCallback;", "getOnClickCallback", "()Lcom/seven/movie/player/mvp/ui/widget/CatonUserLineView$IOnClickCallback;", "setOnClickCallback", "(Lcom/seven/movie/player/mvp/ui/widget/CatonUserLineView$IOnClickCallback;)V", "initView", "", "IOnClickCallback", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.CatonUserLineView */
/* loaded from: classes3.dex */
public final class CatonUserLineView extends FrameLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private IOnClickCallback onClickCallback;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/CatonUserLineView$IOnClickCallback;", "", "changeUserLine", "", "close", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.CatonUserLineView$IOnClickCallback */
    /* loaded from: classes3.dex */
    public interface IOnClickCallback {
        void changeUserLine();

        void close();
    }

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

    @Nullable
    public final IOnClickCallback getOnClickCallback() {
        return this.onClickCallback;
    }

    public final void setOnClickCallback(@Nullable IOnClickCallback iOnClickCallback) {
        this.onClickCallback = iOnClickCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatonUserLineView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatonUserLineView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C5255R.C5262layout.view_caton_user_line, (ViewGroup) this, true);
        SpannableString spannableString = new SpannableString("线路切换");
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        TextView tvCatonChangeLine = (TextView) _$_findCachedViewById(C5255R.C5260id.tvCatonChangeLine);
        Intrinsics.checkNotNullExpressionValue(tvCatonChangeLine, "tvCatonChangeLine");
        tvCatonChangeLine.setText(spannableString);
        ((TextView) _$_findCachedViewById(C5255R.C5260id.tvCatonChangeLine)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.CatonUserLineView$initView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CatonUserLineView.IOnClickCallback onClickCallback = CatonUserLineView.this.getOnClickCallback();
                if (onClickCallback != null) {
                    onClickCallback.changeUserLine();
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivCatonClose)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.CatonUserLineView$initView$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CatonUserLineView.IOnClickCallback onClickCallback = CatonUserLineView.this.getOnClickCallback();
                if (onClickCallback != null) {
                    onClickCallback.close();
                }
            }
        });
    }
}
