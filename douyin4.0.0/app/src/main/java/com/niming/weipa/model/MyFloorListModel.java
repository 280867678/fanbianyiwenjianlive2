package com.niming.weipa.model;

import com.niming.weipa.utils.CommonExt;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class MyFloorListModel {
    private String age;
    private int check;
    private String city;
    private String cover;
    private long createTime;
    private String created_at;
    private int decide_coins;

    /* renamed from: id */
    private int f29315id;
    private int is_attest;
    private int is_like;
    private int like_count;
    private String people;
    private String province;
    private PublishFloorModel publishFloorModel;
    private List<String> serving;
    private List<String> serving_money;
    private int status;
    private String status_text;
    private float sub_money;
    private String title;
    private String user_code;
    private String video;

    public PublishFloorModel getPublishFloorModel() {
        return this.publishFloorModel;
    }

    public void setPublishFloorModel(PublishFloorModel publishFloorModel) {
        this.publishFloorModel = publishFloorModel;
    }

    public MyFloorListModel publishFloorModelAdapter(PublishFloorModel publishFloorModel, MyFloorListModel myFloorListModel) {
        myFloorListModel.f29315id = publishFloorModel.getId();
        myFloorListModel.title = publishFloorModel.getTitle();
        myFloorListModel.people = publishFloorModel.getPeople();
        myFloorListModel.age = publishFloorModel.getAge();
        myFloorListModel.created_at = publishFloorModel.getCreated_at();
        myFloorListModel.province = publishFloorModel.getProvince();
        myFloorListModel.city = publishFloorModel.getCity();
        if (publishFloorModel.getLocalImages().size() > 0) {
            myFloorListModel.cover = publishFloorModel.getLocalImages().get(0).getPath();
        } else {
            myFloorListModel.cover = "";
        }
        myFloorListModel.user_code = publishFloorModel.getUser_code();
        myFloorListModel.is_attest = CommonExt.m6550a().getIs_user_auth();
        myFloorListModel.video = "";
        myFloorListModel.status = 0;
        myFloorListModel.check = -1;
        myFloorListModel.is_like = 0;
        if (publishFloorModel.getDecide_coins().isEmpty()) {
            myFloorListModel.decide_coins = 0;
        } else {
            myFloorListModel.decide_coins = Integer.parseInt(publishFloorModel.getDecide_coins());
        }
        myFloorListModel.status_text = "草稿";
        myFloorListModel.serving = Arrays.asList(publishFloorModel.getServing().split(","));
        myFloorListModel.serving_money = Arrays.asList(publishFloorModel.getServing_money().split(","));
        myFloorListModel.sub_money = publishFloorModel.getSub_money();
        myFloorListModel.createTime = publishFloorModel.getCreateTime();
        return myFloorListModel;
    }

    public String toString() {
        return "MyFloorListModel{id=" + this.f29315id + ", title='" + this.title + "', people='" + this.people + "', age='" + this.age + "', created_at='" + this.created_at + "', province='" + this.province + "', city='" + this.city + "', cover='" + this.cover + "', like_count=" + this.like_count + ", user_code='" + this.user_code + "', is_attest=" + this.is_attest + ", video='" + this.video + "', status=" + this.status + ", check=" + this.check + ", is_like=" + this.is_like + ", decide_coins=" + this.decide_coins + ", status_text='" + this.status_text + "', serving=" + this.serving + ", serving_money=" + this.serving_money + ", sub_money=" + this.sub_money + ", createTime=" + this.createTime + '}';
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public float getSub_money() {
        return this.sub_money;
    }

    public void setSub_money(float f) {
        this.sub_money = f;
    }

    public int getDecide_coins() {
        return this.decide_coins;
    }

    public void setDecide_coins(int i) {
        this.decide_coins = i;
    }

    public int getId() {
        return this.f29315id;
    }

    public void setId(int i) {
        this.f29315id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getPeople() {
        return this.people;
    }

    public void setPeople(String str) {
        this.people = str;
    }

    public String getAge() {
        return this.age;
    }

    public void setAge(String str) {
        this.age = str;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getProvince() {
        return this.province;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getLike_count() {
        return this.like_count;
    }

    public void setLike_count(int i) {
        this.like_count = i;
    }

    public String getUser_code() {
        return this.user_code;
    }

    public void setUser_code(String str) {
        this.user_code = str;
    }

    public int getIs_attest() {
        return this.is_attest;
    }

    public void setIs_attest(int i) {
        this.is_attest = i;
    }

    public String getVideo() {
        return this.video;
    }

    public void setVideo(String str) {
        this.video = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getCheck() {
        return this.check;
    }

    public void setCheck(int i) {
        this.check = i;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public String getStatus_text() {
        return this.status_text;
    }

    public void setStatus_text(String str) {
        this.status_text = str;
    }

    public List<String> getServing() {
        return this.serving;
    }

    public void setServing(List<String> list) {
        this.serving = list;
    }

    public List<String> getServing_money() {
        return this.serving_money;
    }

    public void setServing_money(List<String> list) {
        this.serving_money = list;
    }
}
