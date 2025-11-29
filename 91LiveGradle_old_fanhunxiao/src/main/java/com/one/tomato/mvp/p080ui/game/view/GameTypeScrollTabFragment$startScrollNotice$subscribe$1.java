package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.one.tomato.R$id;
import com.one.tomato.entity.GameTypeData;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.widget.MarqueeTextView;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$startScrollNotice$subscribe$1 */
/* compiled from: GameTypeScrollTabFragment.kt */
final class GameTypeScrollTabFragment$startScrollNotice$subscribe$1<T> implements Consumer<Long> {
    final /* synthetic */ GameTypeScrollTabFragment this$0;

    GameTypeScrollTabFragment$startScrollNotice$subscribe$1(GameTypeScrollTabFragment gameTypeScrollTabFragment) {
        this.this$0 = gameTypeScrollTabFragment;
    }

    public final void accept(Long l) {
        int i = 0;
        Object obj = this.this$0.gameRegisterUserBean.get(Random.Default.nextInt(0, this.this$0.gameRegisterUserBean.size()));
        Intrinsics.checkExpressionValueIsNotNull(obj, "gameRegisterUserBean[nextInt]");
        String string = AppUtil.getString(R.string.game_notice_text1);
        Intrinsics.checkExpressionValueIsNotNull(string, "AppUtil.getString(R.string.game_notice_text1)");
        boolean z = true;
        Object[] objArr = {(String) obj};
        String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(this, *args)");
        MarqueeTextView marqueeTextView = (MarqueeTextView) this.this$0._$_findCachedViewById(R$id.tv_notice);
        if (marqueeTextView != null) {
            marqueeTextView.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) format);
        Object obj2 = this.this$0.gameList.get(Random.Default.nextInt(0, this.this$0.gameList.size()));
        Intrinsics.checkExpressionValueIsNotNull(obj2, "gameList[gameNameIndex]");
        final GameTypeData gameTypeData = (GameTypeData) obj2;
        ArrayList<SubGamesBean> subGames = gameTypeData.getSubGames();
        if (subGames != null && !subGames.isEmpty()) {
            z = false;
        }
        if (!z) {
            final SubGamesBean subGamesBean = gameTypeData.getSubGames().get(Random.Default.nextInt(0, gameTypeData.getSubGames().size()));
            MarqueeTextView marqueeTextView2 = (MarqueeTextView) this.this$0._$_findCachedViewById(R$id.tv_notice);
            if (marqueeTextView2 != null) {
                marqueeTextView2.setOnClickListener(new View.OnClickListener(this) {
                    /* class com.one.tomato.mvp.p080ui.game.view.GameTypeScrollTabFragment$startScrollNotice$subscribe$1.View$OnClickListenerC24551 */
                    final /* synthetic */ GameTypeScrollTabFragment$startScrollNotice$subscribe$1 this$0;

                    {
                        this.this$0 = r1;
                    }

                    public final void onClick(View view) {
                        SubGamesBean subGamesBean = subGamesBean;
                        Intrinsics.checkExpressionValueIsNotNull(subGamesBean, "subGamesBean");
                        if (Intrinsics.areEqual(subGamesBean.getAdType(), "7")) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = this.this$0.this$0.gameList.iterator();
                            while (it.hasNext()) {
                                GameTypeData gameTypeData = (GameTypeData) it.next();
                                Intrinsics.checkExpressionValueIsNotNull(gameTypeData, "its");
                                Iterator<SubGamesBean> it2 = gameTypeData.getSubGames().iterator();
                                while (it2.hasNext()) {
                                    SubGamesBean next = it2.next();
                                    Intrinsics.checkExpressionValueIsNotNull(next, "sub");
                                    next.setSelector(false);
                                    if (Intrinsics.areEqual(next.getAdType(), "7")) {
                                        if (Intrinsics.areEqual(next.getAdGameId(), gameTypeData.getAdGameId())) {
                                            next.setSelector(true);
                                        }
                                        arrayList.add(next);
                                    }
                                }
                            }
                            return;
                        }
                        GameUtils gameUtils = GameUtils.INSTANCE;
                        Context mContext = this.this$0.this$0.getMContext();
                        if (mContext != null) {
                            SubGamesBean subGamesBean2 = subGamesBean;
                            Intrinsics.checkExpressionValueIsNotNull(subGamesBean2, "subGamesBean");
                            gameUtils.clickGame(mContext, subGamesBean2);
                            return;
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    }
                });
            }
            spannableStringBuilder.append((CharSequence) gameTypeData.getAdName());
            Intrinsics.checkExpressionValueIsNotNull(subGamesBean, "subGamesBean");
            SpannableString spannableString = new SpannableString(subGamesBean.getAdName());
            spannableString.setSpan(new C2456xe86137e9(), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) AppUtil.getString(R.string.game_notice_text2));
            spannableStringBuilder.append((CharSequence) String.valueOf(FormatUtil.formatTwo(Double.valueOf(Random.Default.nextDouble(950.0d, 15000.0d)))));
            spannableStringBuilder.append((CharSequence) AppUtil.getString(R.string.common_renmingbi));
            Paint paint = new Paint();
            int measureText = (int) ((paint.measureText(spannableStringBuilder.toString()) / ((float) 3)) / paint.measureText(ConstantUtils.PLACEHOLDER_STR_ONE));
            if (measureText >= 0) {
                while (true) {
                    spannableStringBuilder.append((CharSequence) ConstantUtils.PLACEHOLDER_STR_ONE);
                    if (i == measureText) {
                        break;
                    }
                    i++;
                }
            }
            MarqueeTextView marqueeTextView3 = (MarqueeTextView) this.this$0._$_findCachedViewById(R$id.tv_notice);
            if (marqueeTextView3 != null) {
                marqueeTextView3.setText(spannableStringBuilder);
            }
        }
    }
}
