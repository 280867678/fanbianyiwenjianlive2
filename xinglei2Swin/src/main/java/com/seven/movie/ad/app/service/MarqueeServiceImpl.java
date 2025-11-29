package com.seven.movie.ad.app.service;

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
import com.seven.movie.ad.R$color;
import com.seven.movie.common.utils.NoticeUtils;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.MarqueeService;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(name = "跑马灯服务", path = "/ad/service/MarqueeServiceImpl")
public class MarqueeServiceImpl extends HModelService implements MarqueeService {
    private List<SessionNotice> mSessionNotices;
    private NoticeBizService noticeBizService;

    public List<SessionNotice> getMarqueeData() {
        this.noticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_NOTICE_SERVICE);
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

    public void setMarqueeText(SessionNotice sessionNotice, View view) {
        String file = sessionNotice.getFile();
        TextView textView = (TextView) view;
        textView.setTextColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), R$color.marquee_new_text_color));
        if (sessionNotice.getTargetWay() == 20) {
            file = sessionNotice.getTargetValue().substring(sessionNotice.getTargetValue().lastIndexOf("#") + 1);
            sessionNotice = sessionNotice.getFile();
            int indexOf = sessionNotice.indexOf(file);
            CharSequence spannableString = new SpannableString(sessionNotice);
            if (indexOf != -1) {
                sessionNotice = new ForegroundColorSpan(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), R$color.marquee_new_text_click_color));
                spannableString.setSpan(new UnderlineSpan(), indexOf, file.length() + indexOf, 33);
                spannableString.setSpan(sessionNotice, indexOf, file.length() + indexOf, 17);
            }
            textView.setText(spannableString);
            return;
        }
        sessionNotice = "";
        textView.setText(Html.fromHtml(file.replace("<p>", sessionNotice).replace("</p>", sessionNotice)));
    }

    public void topNoticeToAD(int i) {
        if (!ArrayUtils.isEmpty(this.mSessionNotices)) {
            EventBus.getDefault().post(((SessionNotice) this.mSessionNotices.get(i)).convertAD(), AD.CLICK_BOOT_ADS);
        }
    }

    public PBootADs getNoticeToAd(int i) {
        if (ArrayUtils.isEmpty(this.mSessionNotices)) {
            return 0;
        }
        return ((SessionNotice) this.mSessionNotices.get(i)).convertAD();
    }
}
