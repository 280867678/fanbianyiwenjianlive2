package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.ui.activity.home.RankingNewActivity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Adapter;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAOnNoDoubleClickListener;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

public class MyRankBannerAdapter implements Adapter<View, String> {
    private List<IndexRankEntity> indexRanks;
    private Context mContext;

    public MyRankBannerAdapter(Context context) {
        this.mContext = context;
    }

    public MyRankBannerAdapter(List<IndexRankEntity> list, Context context) {
        this.mContext = context;
        this.indexRanks = list;
    }

    public void fillBannerItem(BGABanner bGABanner, View view, @Nullable String str, int i) {
        initView(view, i);
    }

    private void initView(View view, int i) {
        TextView textView = (TextView) view.findViewById(R.id.tv_left_title);
        View findViewById = view.findViewById(R.id.rl_left);
        i *= 2;
        IndexRankEntity indexRankEntity = (IndexRankEntity) this.indexRanks.get(i);
        final String type = indexRankEntity.getType();
        textView.setText(getTitle(type));
        findViewById.setOnClickListener(new BGAOnNoDoubleClickListener() {
            public void onNoDoubleClick(View view) {
                view = new Intent(MyRankBannerAdapter.this.mContext, RankingNewActivity.class);
                view.putExtra(ConstantUtils.RESULT_FLAG, MyRankBannerAdapter.this.getPosition(type));
                view.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, MyRankBannerAdapter.this.getRankTypeList());
                MyRankBannerAdapter.this.mContext.startActivity(view);
            }
        });
        List avatars = indexRankEntity.getAvatars();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_left_avatars);
        recyclerView.setOnTouchListener(new -$$Lambda$MyRankBannerAdapter$7g01UTAmeLPeXQ8Z2anRAdVJc3A(findViewById));
        LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext, 0, true);
        linearLayoutManager.setStackFromEnd(true);
        RecyclerView.Adapter rankEnterAvatarsAdapter = new RankEnterAvatarsAdapter(R.layout.fq_item_layout_head_view_rank_enter);
        recyclerView.setAdapter(rankEnterAvatarsAdapter);
        recyclerView.setLayoutManager(linearLayoutManager);
        rankEnterAvatarsAdapter.bindToRecyclerView(recyclerView);
        rankEnterAvatarsAdapter.setNewData(avatars);
        View findViewById2 = view.findViewById(R.id.line);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_right_title);
        View findViewById3 = view.findViewById(R.id.rl_right);
        findViewById2.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.fq_D9D9D9));
        i++;
        if (i > this.indexRanks.size() - 1) {
            findViewById2.setVisibility(8);
            findViewById3.setVisibility(8);
            return;
        }
        IndexRankEntity indexRankEntity2 = (IndexRankEntity) this.indexRanks.get(i);
        type = indexRankEntity2.getType();
        textView2.setText(getTitle(type));
        findViewById2.setVisibility(0);
        findViewById3.setVisibility(0);
        findViewById3.setOnClickListener(new BGAOnNoDoubleClickListener() {
            public void onNoDoubleClick(View view) {
                view = new Intent(MyRankBannerAdapter.this.mContext, RankingNewActivity.class);
                view.putExtra(ConstantUtils.RESULT_FLAG, MyRankBannerAdapter.this.getPosition(type));
                view.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, MyRankBannerAdapter.this.getRankTypeList());
                MyRankBannerAdapter.this.mContext.startActivity(view);
            }
        });
        i = indexRankEntity2.getAvatars();
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.rv_right_avatars);
        recyclerView2.setOnTouchListener(new -$$Lambda$MyRankBannerAdapter$WEyPs7glzdayrTyu9easiVMMYSc(findViewById3));
        LayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext, 0, true);
        linearLayoutManager2.setStackFromEnd(true);
        RecyclerView.Adapter rankEnterAvatarsAdapter2 = new RankEnterAvatarsAdapter(R.layout.fq_item_layout_head_view_rank_enter);
        recyclerView2.setAdapter(rankEnterAvatarsAdapter2);
        recyclerView2.setLayoutManager(linearLayoutManager2);
        rankEnterAvatarsAdapter2.bindToRecyclerView(recyclerView2);
        rankEnterAvatarsAdapter2.setNewData(i);
    }

    static /* synthetic */ boolean lambda$initView$0(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            view.performClick();
        }
        return null;
    }

    static /* synthetic */ boolean lambda$initView$1(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            view.performClick();
        }
        return null;
    }

    private String getTitle(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1309357992) {
            if (hashCode != -1184259671) {
                if (hashCode == -622460826) {
                    if (str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR) != null) {
                        str = 2;
                        if (str == null) {
                            return this.mContext.getString(R.string.fq_idol);
                        }
                        if (str == 1) {
                            return this.mContext.getString(R.string.fq_rich_man);
                        }
                        if (str == 2) {
                            return "";
                        }
                        return this.mContext.getString(R.string.fq_week_star_gift);
                    }
                }
            } else if (str.equals(ConstantUtils.RANK_TYPE_INCOME) != null) {
                str = null;
                if (str == null) {
                    return this.mContext.getString(R.string.fq_idol);
                }
                if (str == 1) {
                    return this.mContext.getString(R.string.fq_rich_man);
                }
                if (str == 2) {
                    return this.mContext.getString(R.string.fq_week_star_gift);
                }
                return "";
            }
        } else if (str.equals(ConstantUtils.RANK_TYPE_EXPENSE) != null) {
            str = true;
            if (str == null) {
                return this.mContext.getString(R.string.fq_idol);
            }
            if (str == 1) {
                return this.mContext.getString(R.string.fq_rich_man);
            }
            if (str == 2) {
                return "";
            }
            return this.mContext.getString(R.string.fq_week_star_gift);
        }
        str = -1;
        if (str == null) {
            return this.mContext.getString(R.string.fq_idol);
        }
        if (str == 1) {
            return this.mContext.getString(R.string.fq_rich_man);
        }
        if (str == 2) {
            return this.mContext.getString(R.string.fq_week_star_gift);
        }
        return "";
    }

    private int getPosition(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1309357992) {
            if (hashCode != -1184259671) {
                if (hashCode == -622460826) {
                    if (str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR) != null) {
                        str = 2;
                        if (str == null) {
                            return 0;
                        }
                        if (str != 1) {
                            return str == 2 ? 0 : 2;
                        } else {
                            return 1;
                        }
                    }
                }
            } else if (str.equals(ConstantUtils.RANK_TYPE_INCOME) != null) {
                str = null;
                if (str == null) {
                    return 0;
                }
                if (str != 1) {
                    return 1;
                }
                if (str == 2) {
                }
            }
        } else if (str.equals(ConstantUtils.RANK_TYPE_EXPENSE) != null) {
            str = true;
            if (str == null) {
                return 0;
            }
            if (str != 1) {
                return 1;
            }
            if (str == 2) {
            }
        }
        str = -1;
        if (str == null) {
            return 0;
        }
        if (str != 1) {
            return 1;
        }
        if (str == 2) {
        }
    }

    private ArrayList<String> getRankTypeList() {
        List list = this.indexRanks;
        if (list != null) {
            if (!list.isEmpty()) {
                ArrayList<String> arrayList = new ArrayList();
                for (IndexRankEntity type : this.indexRanks) {
                    arrayList.add(type.getType());
                }
                return arrayList;
            }
        }
        return null;
    }
}
