package com.seven.movie.home.mvp.ui.adapter.live.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.live.bean.ActorRanking;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.ui.utils.PlayerTransform;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J$\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0002J\u001e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0016¨\u0006\u0016"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/provider/RankProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "p2", "", "layout", "loadImage", "urlList", "", "", "viewList", "Landroid/widget/ImageView;", "setCharmAvatarList", "it", "setStrengthAvatarList", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RankProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public int viewType() {
        return 0;
    }

    public int layout() {
        return R.layout.item_home_live_rank;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        if (multiTypeItem != null) {
            ActorRanking actorRanking = (ActorRanking) multiTypeItem.getData();
            if (actorRanking != null) {
                Object obj;
                int i2;
                i = hLWBaseViewHolder.getView(R.id.ll_rank);
                Intrinsics.checkNotNullExpressionValue(i, "holder.getView<View>(R.id.ll_rank)");
                Collection collection = actorRanking.charmAvatarList;
                if (collection != null) {
                    if (!collection.isEmpty()) {
                        obj = null;
                        if (obj != null) {
                            collection = actorRanking.strengthAvatarList;
                            if (collection != null) {
                                if (collection.isEmpty()) {
                                    obj = null;
                                    if (obj != null) {
                                        i2 = 8;
                                        i.setVisibility(i2);
                                        i = actorRanking.charmAvatarList;
                                        if (i != 0) {
                                            if (i.isEmpty() != 0) {
                                                i = 0;
                                                if (i == 0) {
                                                    i = actorRanking.charmAvatarList;
                                                    Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                                    setCharmAvatarList(hLWBaseViewHolder, i);
                                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                                }
                                                i = actorRanking.strengthAvatarList;
                                                if (i != 0) {
                                                    if (i.isEmpty() == 0) {
                                                        i = 0;
                                                        if (i != 0) {
                                                            multiTypeItem = actorRanking.strengthAvatarList;
                                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                                        }
                                                    }
                                                }
                                                i = 1;
                                                if (i != 0) {
                                                    multiTypeItem = actorRanking.strengthAvatarList;
                                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                                }
                                            }
                                        }
                                        i = 1;
                                        if (i == 0) {
                                            i = actorRanking.charmAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                            setCharmAvatarList(hLWBaseViewHolder, i);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                        }
                                        i = actorRanking.strengthAvatarList;
                                        if (i != 0) {
                                            if (i.isEmpty() == 0) {
                                                i = 0;
                                                if (i != 0) {
                                                    multiTypeItem = actorRanking.strengthAvatarList;
                                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                                }
                                            }
                                        }
                                        i = 1;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                            }
                            obj = 1;
                            if (obj != null) {
                                i2 = 8;
                                i.setVisibility(i2);
                                i = actorRanking.charmAvatarList;
                                if (i != 0) {
                                    if (i.isEmpty() != 0) {
                                        i = 0;
                                        if (i == 0) {
                                            i = actorRanking.charmAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                            setCharmAvatarList(hLWBaseViewHolder, i);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                        }
                                        i = actorRanking.strengthAvatarList;
                                        if (i != 0) {
                                            if (i.isEmpty() == 0) {
                                                i = 0;
                                                if (i != 0) {
                                                    multiTypeItem = actorRanking.strengthAvatarList;
                                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                                }
                                            }
                                        }
                                        i = 1;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                                i = 1;
                                if (i == 0) {
                                    i = actorRanking.charmAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                    setCharmAvatarList(hLWBaseViewHolder, i);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                }
                                i = actorRanking.strengthAvatarList;
                                if (i != 0) {
                                    if (i.isEmpty() == 0) {
                                        i = 0;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                                i = 1;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                        i2 = 0;
                        i.setVisibility(i2);
                        i = actorRanking.charmAvatarList;
                        if (i != 0) {
                            if (i.isEmpty() != 0) {
                                i = 0;
                                if (i == 0) {
                                    i = actorRanking.charmAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                    setCharmAvatarList(hLWBaseViewHolder, i);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                }
                                i = actorRanking.strengthAvatarList;
                                if (i != 0) {
                                    if (i.isEmpty() == 0) {
                                        i = 0;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                                i = 1;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                        i = 1;
                        if (i == 0) {
                            i = actorRanking.charmAvatarList;
                            Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                            setCharmAvatarList(hLWBaseViewHolder, i);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                        }
                        i = actorRanking.strengthAvatarList;
                        if (i != 0) {
                            if (i.isEmpty() == 0) {
                                i = 0;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                        i = 1;
                        if (i != 0) {
                            multiTypeItem = actorRanking.strengthAvatarList;
                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                        }
                    }
                }
                obj = 1;
                if (obj != null) {
                    collection = actorRanking.strengthAvatarList;
                    if (collection != null) {
                        if (collection.isEmpty()) {
                            obj = null;
                            if (obj != null) {
                                i2 = 8;
                                i.setVisibility(i2);
                                i = actorRanking.charmAvatarList;
                                if (i != 0) {
                                    if (i.isEmpty() != 0) {
                                        i = 0;
                                        if (i == 0) {
                                            i = actorRanking.charmAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                            setCharmAvatarList(hLWBaseViewHolder, i);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                        }
                                        i = actorRanking.strengthAvatarList;
                                        if (i != 0) {
                                            if (i.isEmpty() == 0) {
                                                i = 0;
                                                if (i != 0) {
                                                    multiTypeItem = actorRanking.strengthAvatarList;
                                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                                }
                                            }
                                        }
                                        i = 1;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                                i = 1;
                                if (i == 0) {
                                    i = actorRanking.charmAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                    setCharmAvatarList(hLWBaseViewHolder, i);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                }
                                i = actorRanking.strengthAvatarList;
                                if (i != 0) {
                                    if (i.isEmpty() == 0) {
                                        i = 0;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                                i = 1;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                    }
                    obj = 1;
                    if (obj != null) {
                        i2 = 8;
                        i.setVisibility(i2);
                        i = actorRanking.charmAvatarList;
                        if (i != 0) {
                            if (i.isEmpty() != 0) {
                                i = 0;
                                if (i == 0) {
                                    i = actorRanking.charmAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                                    setCharmAvatarList(hLWBaseViewHolder, i);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                                }
                                i = actorRanking.strengthAvatarList;
                                if (i != 0) {
                                    if (i.isEmpty() == 0) {
                                        i = 0;
                                        if (i != 0) {
                                            multiTypeItem = actorRanking.strengthAvatarList;
                                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                        }
                                    }
                                }
                                i = 1;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                        i = 1;
                        if (i == 0) {
                            i = actorRanking.charmAvatarList;
                            Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                            setCharmAvatarList(hLWBaseViewHolder, i);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                        }
                        i = actorRanking.strengthAvatarList;
                        if (i != 0) {
                            if (i.isEmpty() == 0) {
                                i = 0;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                        i = 1;
                        if (i != 0) {
                            multiTypeItem = actorRanking.strengthAvatarList;
                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                        }
                    }
                }
                i2 = 0;
                i.setVisibility(i2);
                i = actorRanking.charmAvatarList;
                if (i != 0) {
                    if (i.isEmpty() != 0) {
                        i = 0;
                        if (i == 0) {
                            i = actorRanking.charmAvatarList;
                            Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                            setCharmAvatarList(hLWBaseViewHolder, i);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                        }
                        i = actorRanking.strengthAvatarList;
                        if (i != 0) {
                            if (i.isEmpty() == 0) {
                                i = 0;
                                if (i != 0) {
                                    multiTypeItem = actorRanking.strengthAvatarList;
                                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                                }
                            }
                        }
                        i = 1;
                        if (i != 0) {
                            multiTypeItem = actorRanking.strengthAvatarList;
                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                        }
                    }
                }
                i = 1;
                if (i == 0) {
                    i = actorRanking.charmAvatarList;
                    Intrinsics.checkNotNullExpressionValue(i, "it.charmAvatarList");
                    setCharmAvatarList(hLWBaseViewHolder, i);
                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_charm});
                }
                i = actorRanking.strengthAvatarList;
                if (i != 0) {
                    if (i.isEmpty() == 0) {
                        i = 0;
                        if (i != 0) {
                            multiTypeItem = actorRanking.strengthAvatarList;
                            Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                            setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                        }
                    }
                }
                i = 1;
                if (i != 0) {
                    multiTypeItem = actorRanking.strengthAvatarList;
                    Intrinsics.checkNotNullExpressionValue(multiTypeItem, "it.strengthAvatarList");
                    setStrengthAvatarList(hLWBaseViewHolder, multiTypeItem);
                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_strength});
                }
            }
        }
    }

    private final void setCharmAvatarList(HLWBaseViewHolder hLWBaseViewHolder, List<String> list) {
        View view = hLWBaseViewHolder.getView(R.id.rl_top_1);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.rl_top_1)");
        view.setVisibility(0);
        r0 = new ImageView[3];
        View view2 = hLWBaseViewHolder.getView(R.id.iv_top_1);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.iv_top_1)");
        r0[0] = (ImageView) view2;
        View view3 = hLWBaseViewHolder.getView(R.id.iv_top_2);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.iv_top_2)");
        r0[1] = (ImageView) view3;
        hLWBaseViewHolder = hLWBaseViewHolder.getView(R.id.iv_top_3);
        Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "holder.getView(R.id.iv_top_3)");
        r0[2] = (ImageView) hLWBaseViewHolder;
        loadImage(list, CollectionsKt.listOf(r0));
    }

    private final void setStrengthAvatarList(HLWBaseViewHolder hLWBaseViewHolder, List<String> list) {
        View view = hLWBaseViewHolder.getView(R.id.rl_strength_1);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView<View>(R.id.rl_strength_1)");
        view.setVisibility(0);
        r0 = new ImageView[3];
        View view2 = hLWBaseViewHolder.getView(R.id.iv_strength_1);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.iv_strength_1)");
        r0[0] = (ImageView) view2;
        View view3 = hLWBaseViewHolder.getView(R.id.iv_strength_2);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.iv_strength_2)");
        r0[1] = (ImageView) view3;
        hLWBaseViewHolder = hLWBaseViewHolder.getView(R.id.iv_strength_3);
        Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "holder.getView(R.id.iv_strength_3)");
        r0[2] = (ImageView) hLWBaseViewHolder;
        loadImage(list, CollectionsKt.listOf(r0));
    }

    private final void loadImage(List<String> list, List<? extends ImageView> list2) {
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerSmallAvatar();
        int i = 0;
        for (Object next : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            if (i < list2.size()) {
                ImageView imageView = (ImageView) list2.get(i);
                imageView.setVisibility(0);
                hImageConfig.loadImg(imageView, PlayerTransform.INSTANCE.checkLiveUrl(str), true);
                i = i2;
            } else {
                return;
            }
        }
    }
}
