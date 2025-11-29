package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.ToastUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$4 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$addClick$4 implements View.OnClickListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$addClick$4(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void onClick(View view) {
        if (this.this$0.postList != null) {
            PostList postList = this.this$0.postList;
            if (postList == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (AppUtil.isFastClick(postList.getId(), ConstantUtils.MAX_ITEM_NUM)) {
                ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
            } else {
                CinemaDetailActivity cinemaDetailActivity = this.this$0;
                cinemaDetailActivity.thumbUp(cinemaDetailActivity.postList);
                PostList postList2 = this.this$0.postList;
                if (postList2 == null || postList2.getIsThumbUp() != 0) {
                    PostList postList3 = this.this$0.postList;
                    if (postList3 != null) {
                        if (postList3.getGoodNum() > 0) {
                            PostList postList4 = this.this$0.postList;
                            if (postList4 != null) {
                                PostList postList5 = this.this$0.postList;
                                if (postList5 != null) {
                                    postList4.setGoodNum(postList5.getGoodNum() - 1);
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        }
                        PostList postList6 = this.this$0.postList;
                        if (postList6 != null) {
                            if (postList6.getGoodNum() >= 10000) {
                                TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.text_video_zan);
                                if (textView != null) {
                                    StringBuilder sb = new StringBuilder();
                                    PostList postList7 = this.this$0.postList;
                                    if (postList7 != null) {
                                        sb.append(FormatUtil.formatOne(Double.valueOf((double) (postList7.getGoodNum() / ConstantUtils.MAX_ITEM_NUM))));
                                        sb.append((char) 19975);
                                        textView.setText(sb.toString());
                                    } else {
                                        Intrinsics.throwNpe();
                                        throw null;
                                    }
                                }
                            } else {
                                TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.text_video_zan);
                                if (textView2 != null) {
                                    PostList postList8 = this.this$0.postList;
                                    if (postList8 != null) {
                                        textView2.setText(String.valueOf(postList8.getGoodNum()));
                                    } else {
                                        Intrinsics.throwNpe();
                                        throw null;
                                    }
                                }
                            }
                            PostList postList9 = this.this$0.postList;
                            if (postList9 != null) {
                                postList9.setIsThumbUp(0);
                                ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R$id.image_video_zan);
                                if (imageView != null) {
                                    Context context = this.this$0.getMContext();
                                    if (context != null) {
                                        imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.icon_new_post_zan));
                                    } else {
                                        Intrinsics.throwNpe();
                                        throw null;
                                    }
                                }
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else {
                    PostList postList10 = this.this$0.postList;
                    if (postList10 != null) {
                        postList10.setIsThumbUp(1);
                        PostList postList11 = this.this$0.postList;
                        if (postList11 != null) {
                            PostList postList12 = this.this$0.postList;
                            if (postList12 != null) {
                                postList11.setGoodNum(postList12.getGoodNum() + 1);
                                PostList postList13 = this.this$0.postList;
                                if (postList13 != null) {
                                    if (postList13.getGoodNum() >= 10000) {
                                        TextView textView3 = (TextView) this.this$0._$_findCachedViewById(R$id.text_video_zan);
                                        if (textView3 != null) {
                                            StringBuilder sb2 = new StringBuilder();
                                            PostList postList14 = this.this$0.postList;
                                            if (postList14 != null) {
                                                sb2.append(FormatUtil.formatOne(Double.valueOf((double) (postList14.getGoodNum() / ConstantUtils.MAX_ITEM_NUM))));
                                                sb2.append((char) 19975);
                                                textView3.setText(sb2.toString());
                                            } else {
                                                Intrinsics.throwNpe();
                                                throw null;
                                            }
                                        }
                                    } else {
                                        TextView textView4 = (TextView) this.this$0._$_findCachedViewById(R$id.text_video_zan);
                                        if (textView4 != null) {
                                            PostList postList15 = this.this$0.postList;
                                            if (postList15 != null) {
                                                textView4.setText(String.valueOf(postList15.getGoodNum()));
                                            } else {
                                                Intrinsics.throwNpe();
                                                throw null;
                                            }
                                        }
                                    }
                                    ImageView imageView2 = (ImageView) this.this$0._$_findCachedViewById(R$id.image_video_zan);
                                    if (imageView2 != null) {
                                        imageView2.setImageResource(R.drawable.icon_new_post_zan_ok);
                                        return;
                                    }
                                    return;
                                }
                                Intrinsics.throwNpe();
                                throw null;
                            }
                            Intrinsics.throwNpe();
                            throw null;
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
    }
}
