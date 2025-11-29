package com.seven.movie.p060ad.app.service;

import android.text.Html;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.NoticeUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.MarqueeService;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.p060ad.C3685R;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(name = "跑马灯服务", path = RouterHub.ADComponent.FETCH_MARQUEE_SERVICE)
/* renamed from: com.seven.movie.ad.app.service.MarqueeServiceImpl */
/* loaded from: classes8.dex */
public class MarqueeServiceImpl extends HModelService implements MarqueeService {
    private List<SessionNotice> mSessionNotices;
    private NoticeBizService noticeBizService;

    @Override // com.seven.movie.commonservice.p069ad.service.MarqueeService
    public List<SessionNotice> getMarqueeData() {
        this.noticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE);
        List<SessionNotice> fetchTopNotice = this.noticeBizService.fetchTopNotice();
        this.mSessionNotices = fetchTopNotice;
        if (ArrayUtils.isEmpty(fetchTopNotice)) {
            return new ArrayList();
        }
        if (NoticeUtils.isHaveCurrentTopShow(fetchTopNotice)) {
            SessionManager.getDefault().setTopLastTime(System.currentTimeMillis());
        }
        return fetchTopNotice;
    }

    @Override // com.seven.movie.commonservice.p069ad.service.MarqueeService
    public void setMarqueeText(SessionNotice sessionNotice, View view) {
        String file = sessionNotice.getFile();
        TextView textView = (TextView) view;
        textView.setTextColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C3685R.C3688color.marquee_new_text_color));
        if (sessionNotice.getTargetWay() == 20) {
            String substring = sessionNotice.getTargetValue().substring(sessionNotice.getTargetValue().lastIndexOf("#") + 1);
            String file2 = sessionNotice.getFile();
            int indexOf = file2.indexOf(substring);
            SpannableString spannableString = new SpannableString(file2);
            if (indexOf != -1) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C3685R.C3688color.marquee_new_text_click_color));
                spannableString.setSpan(new UnderlineSpan(), indexOf, substring.length() + indexOf, 33);
                spannableString.setSpan(foregroundColorSpan, indexOf, substring.length() + indexOf, 17);
            }
            textView.setText(spannableString);
            return;
        }
        textView.setText(Html.fromHtml(file.replace("<p>", "").replace("</p>", "")));
    }

    @Override // com.seven.movie.commonservice.p069ad.service.MarqueeService
    public void topNoticeToAD(int i) {
        if (!ArrayUtils.isEmpty(this.mSessionNotices)) {
            EventBus.getDefault().post(this.mSessionNotices.get(i).convertAD(), EventBusHub.AbstractC4272AD.CLICK_BOOT_ADS);
        }
    }

    @Override // com.seven.movie.commonservice.p069ad.service.MarqueeService
    public PBootADs getNoticeToAd(int i) {
        if (ArrayUtils.isEmpty(this.mSessionNotices)) {
            return null;
        }
        return this.mSessionNotices.get(i).convertAD();
    }
}
