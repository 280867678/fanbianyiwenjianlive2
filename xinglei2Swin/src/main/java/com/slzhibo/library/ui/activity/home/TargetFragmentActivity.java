package com.slzhibo.library.ui.activity.home;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.ui.fragment.HomeHotFragment;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate;
import com.slzhibo.library.utils.ConstantUtils;

public class TargetFragmentActivity extends BaseActivity {
    private BGATitleBar bgaTitleBar;
    private FrameLayout flContentView;
    private LinearLayout llTitleTopBg;
    private String typeFlag;

    protected BasePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_target_fragment;
    }

    public void initView(Bundle bundle) {
        this.typeFlag = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        this.llTitleTopBg = (LinearLayout) findViewById(R.id.ll_title_top_bg);
        this.bgaTitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        this.flContentView = (FrameLayout) findViewById(R.id.fl_content_view);
        initTitleBar();
        bundle = getBaseFragment(this.typeFlag);
        if (bundle != null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fl_content_view, bundle).commitAllowingStateLoss();
        }
    }

    private void initTitleBar() {
        this.bgaTitleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
        this.bgaTitleBar.setTitleText(getTitleStr(this.typeFlag));
        this.bgaTitleBar.setDelegate(new Delegate() {
            public void onClickRightCtv() {
            }

            public void onClickRightSecondaryCtv() {
            }

            public void onClickTitleCtv() {
            }

            public void onClickLeftCtv() {
                TargetFragmentActivity.this.onBackPressed();
            }
        });
    }

    private BaseFragment getBaseFragment(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -353951458) {
            if (hashCode != 96673) {
                if (hashCode == 989204668) {
                    if (str.equals("recommend") != null) {
                        str = true;
                        if (str == null) {
                            return HomeAttentionFragment.newInstance(true);
                        }
                        if (str == 1) {
                            return HomeHotFragment.newInstance(true);
                        }
                        if (str == 2) {
                            return null;
                        }
                        return LiveHomeFragment.newInstance();
                    }
                }
            } else if (str.equals("all") != null) {
                str = 2;
                if (str == null) {
                    return HomeAttentionFragment.newInstance(true);
                }
                if (str == 1) {
                    return HomeHotFragment.newInstance(true);
                }
                if (str == 2) {
                    return LiveHomeFragment.newInstance();
                }
                return null;
            }
        } else if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION) != null) {
            str = null;
            if (str == null) {
                return HomeAttentionFragment.newInstance(true);
            }
            if (str == 1) {
                return HomeHotFragment.newInstance(true);
            }
            if (str == 2) {
                return null;
            }
            return LiveHomeFragment.newInstance();
        }
        str = -1;
        if (str == null) {
            return HomeAttentionFragment.newInstance(true);
        }
        if (str == 1) {
            return HomeHotFragment.newInstance(true);
        }
        if (str == 2) {
            return LiveHomeFragment.newInstance();
        }
        return null;
    }

    private String getTitleStr(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -353951458) {
            if (hashCode != 96673) {
                if (hashCode == 989204668) {
                    if (str.equals("recommend") != null) {
                        str = true;
                        if (str == null) {
                            return getString(R.string.fq_home_attention);
                        }
                        if (str == 1) {
                            return getString(R.string.fq_home_hot);
                        }
                        if (str == 2) {
                            return "";
                        }
                        return getString(R.string.fq_home_all);
                    }
                }
            } else if (str.equals("all") != null) {
                str = 2;
                if (str == null) {
                    return getString(R.string.fq_home_attention);
                }
                if (str == 1) {
                    return getString(R.string.fq_home_hot);
                }
                if (str == 2) {
                    return getString(R.string.fq_home_all);
                }
                return "";
            }
        } else if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION) != null) {
            str = null;
            if (str == null) {
                return getString(R.string.fq_home_attention);
            }
            if (str == 1) {
                return getString(R.string.fq_home_hot);
            }
            if (str == 2) {
                return "";
            }
            return getString(R.string.fq_home_all);
        }
        str = -1;
        if (str == null) {
            return getString(R.string.fq_home_attention);
        }
        if (str == 1) {
            return getString(R.string.fq_home_hot);
        }
        if (str == 2) {
            return getString(R.string.fq_home_all);
        }
        return "";
    }
}
