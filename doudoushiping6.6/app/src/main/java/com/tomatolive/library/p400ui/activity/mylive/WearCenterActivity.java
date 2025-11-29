package com.tomatolive.library.p400ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.model.LabelEntity;
import com.tomatolive.library.p400ui.adapter.HomeMenuTagAdapter;
import com.tomatolive.library.p400ui.fragment.WearCenterSpeakMedalFragment;
import com.tomatolive.library.p400ui.view.widget.DrawableTransitionPagerTitleView;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.C19965e;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19954a;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d;

/* renamed from: com.tomatolive.library.ui.activity.mylive.WearCenterActivity */
/* loaded from: classes5.dex */
public class WearCenterActivity extends BaseActivity {
    private int currentIndex = 0;

    @Override // com.tomatolive.library.base.BaseActivity
    protected C14432a createPresenter() {
        return null;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_wear_center;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C14375R.string.fq_achieve_wear_center);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(C14375R.C14378id.magic_indicator), (ViewPager) findViewById(C14375R.C14378id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    private List<BaseFragment> getFragmentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WearCenterSpeakMedalFragment.newInstance());
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        ArrayList arrayList = new ArrayList();
        for (String str : getResources().getStringArray(C14375R.array.fq_achieve_wear_center_menu)) {
            arrayList.add(new LabelEntity(str));
        }
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new C146951(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        C19965e.m8598a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.activity.mylive.WearCenterActivity$1 */
    /* loaded from: classes5.dex */
    public class C146951 extends AbstractC19954a {
        final /* synthetic */ List val$fragmentList;
        final /* synthetic */ List val$itemList;
        final /* synthetic */ ViewPager val$pager;

        C146951(List list, List list2, ViewPager viewPager) {
            this.val$fragmentList = list;
            this.val$itemList = list2;
            this.val$pager = viewPager;
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19954a
        public int getCount() {
            List list = this.val$fragmentList;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19954a
        public AbstractC19957d getTitleView(Context context, final int i) {
            DrawableTransitionPagerTitleView drawableTransitionPagerTitleView = new DrawableTransitionPagerTitleView(context);
            drawableTransitionPagerTitleView.setText(((LabelEntity) this.val$itemList.get(i)).name);
            drawableTransitionPagerTitleView.setTextSize(2, 14.0f);
            drawableTransitionPagerTitleView.setNormalColor(ContextCompat.getColor(context, C14375R.color.fq_tab_menu_text_color));
            drawableTransitionPagerTitleView.setSelectedColor(ContextCompat.getColor(context, C14375R.color.image_color_white));
            final ViewPager viewPager = this.val$pager;
            drawableTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$WearCenterActivity$1$XW6kew8RvYXkYE30yKVoLAul820
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i, false);
                }
            });
            return drawableTransitionPagerTitleView;
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19954a
        public AbstractC19956c getIndicator(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(WearCenterActivity.this.mContext, C14375R.color.fq_color_transparent)));
            linePagerIndicator.setMode(1);
            return linePagerIndicator;
        }
    }
}
