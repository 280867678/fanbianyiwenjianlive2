package com.one.cucumber.entity;

import com.one.cucumber.entity.rank.RankBeans;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class HomeCombineBean implements Serializable {
    private int movPayRecommendCount;
    private List<PayMovieListBean> movPayRecommendList;
    private List<RankBeans> rankingResult;
    private List<ChannelAvStarNewBean> recommandActorList;
    private List<CommunityBean> squareHomeList;
    private int todayNewSquare;
    private List<RankBean> todayRankingdMov;
    private List<DayRecommendBean> todayRecommandMov;
    private List<ChannelBean> wonderfulMov;

    public int getMovPayRecommendCount() {
        return this.movPayRecommendCount;
    }

    public void setMovPayRecommendCount(int i) {
        this.movPayRecommendCount = i;
    }

    public int getTodayNewSquare() {
        return this.todayNewSquare;
    }

    public void setTodayNewSquare(int i) {
        this.todayNewSquare = i;
    }

    public List<RankBeans> getRankingResult() {
        return this.rankingResult;
    }

    public void setRankingResult(List<RankBeans> list) {
        this.rankingResult = list;
    }

    public List<CommunityBean> getSquareHomeList() {
        return this.squareHomeList;
    }

    public void setSquareHomeList(List<CommunityBean> list) {
        this.squareHomeList = list;
    }

    public List<PayMovieListBean> getMovPayRecommendList() {
        return this.movPayRecommendList;
    }

    public void setMovPayRecommendList(List<PayMovieListBean> list) {
        this.movPayRecommendList = list;
    }

    public List<RankBean> getTodayRankingdMov() {
        return this.todayRankingdMov;
    }

    public void setTodayRankingdMov(List<RankBean> list) {
        this.todayRankingdMov = list;
    }

    public List<ChannelBean> getWonderfulMov() {
        return this.wonderfulMov;
    }

    public void setWonderfulMov(List<ChannelBean> list) {
        this.wonderfulMov = list;
    }

    public List<ChannelAvStarNewBean> getRecommandActorList() {
        return this.recommandActorList;
    }

    public void setRecommandActorList(List<ChannelAvStarNewBean> list) {
        this.recommandActorList = list;
    }

    public List<DayRecommendBean> getTodayRecommandMov() {
        return this.todayRecommandMov;
    }

    public void setTodayRecommandMov(List<DayRecommendBean> list) {
        this.todayRecommandMov = list;
    }
}
