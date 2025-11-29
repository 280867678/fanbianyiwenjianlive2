package com.ffmpeg.util.entity;

import kotlin.text.Typography;

/* loaded from: classes7.dex */
public class VideoSet {
    private int addTailLeaderTextHeight;
    private int addTailLeaderTextWidth;
    private boolean fixedLogo;
    private int lTailLeaderTxtX;
    private int lTailLeaderTxtY;
    private int pTailLeaderTxtX;
    private int pTailLeaderTxtY;
    public String outputVideoPath = "";
    public String mainVideoPath = "";
    private String portraitFilmTitlePath = "";
    private String portraitTailLeaderPath = "";
    private String landscapeFilmTitlePath = "";
    private String landscapeTailLeaderPath = "";
    private String logoPath = "";
    private String addWaterMarkText = "";
    private String addWaterMarkTailLeaderPath = "";
    private int outputHeight = 480;

    public int getAddTailLeaderTextHeight() {
        return this.addTailLeaderTextHeight;
    }

    public int getAddTailLeaderTextWidth() {
        return this.addTailLeaderTextWidth;
    }

    public String getAddWaterMarkTailLeaderPath() {
        return this.addWaterMarkTailLeaderPath;
    }

    public String getAddWaterMarkText() {
        return this.addWaterMarkText;
    }

    public String getLandscapeFilmTitlePath() {
        return this.landscapeFilmTitlePath;
    }

    public String getLandscapeTailLeaderPath() {
        return this.landscapeTailLeaderPath;
    }

    public String getLogoPath() {
        return this.logoPath;
    }

    public String getMainVideoPath() {
        return this.mainVideoPath;
    }

    public int getOutputHeight() {
        return this.outputHeight;
    }

    public String getOutputVideoPath() {
        return this.outputVideoPath;
    }

    public String getPortraitFilmTitlePath() {
        return this.portraitFilmTitlePath;
    }

    public String getPortraitTailLeaderPath() {
        return this.portraitTailLeaderPath;
    }

    public int getlTailLeaderTxtX() {
        return this.lTailLeaderTxtX;
    }

    public int getlTailLeaderTxtY() {
        return this.lTailLeaderTxtY;
    }

    public int getpTailLeaderTxtX() {
        return this.pTailLeaderTxtX;
    }

    public int getpTailLeaderTxtY() {
        return this.pTailLeaderTxtY;
    }

    public boolean isFixedLogo() {
        return this.fixedLogo;
    }

    public void setAddTailLeaderTextHeight(int i) {
        this.addTailLeaderTextHeight = i;
    }

    public void setAddTailLeaderTextWidth(int i) {
        this.addTailLeaderTextWidth = i;
    }

    public void setAddWaterMarkTailLeaderPath(String str) {
        this.addWaterMarkTailLeaderPath = str;
    }

    public void setAddWaterMarkText(String str) {
        this.addWaterMarkText = str;
    }

    public void setFixedLogo(boolean z) {
        this.fixedLogo = z;
    }

    public void setLandscapeFilmTitlePath(String str) {
        this.landscapeFilmTitlePath = str;
    }

    public void setLandscapeTailLeaderPath(String str) {
        this.landscapeTailLeaderPath = str;
    }

    public void setLogoPath(String str) {
        this.logoPath = str;
    }

    public void setMainVideoPath(String str) {
        this.mainVideoPath = str;
    }

    public void setOutputHeight(int i) {
        this.outputHeight = i;
    }

    public void setOutputVideoPath(String str) {
        this.outputVideoPath = str;
    }

    public void setPortraitFilmTitlePath(String str) {
        this.portraitFilmTitlePath = str;
    }

    public void setPortraitTailLeaderPath(String str) {
        this.portraitTailLeaderPath = str;
    }

    public void setlTailLeaderTxtX(int i) {
        this.lTailLeaderTxtX = i;
    }

    public void setlTailLeaderTxtY(int i) {
        this.lTailLeaderTxtY = i;
    }

    public void setpTailLeaderTxtX(int i) {
        this.pTailLeaderTxtX = i;
    }

    public void setpTailLeaderTxtY(int i) {
        this.pTailLeaderTxtY = i;
    }

    public String toString() {
        return "{\"outputVideoPath\":\"" + this.outputVideoPath + Typography.quote + ",\"mainVideoPath\":\"" + this.mainVideoPath + Typography.quote + ",\"portraitFilmTitlePath\":\"" + this.portraitFilmTitlePath + Typography.quote + ",\"portraitTailLeaderPath\":\"" + this.portraitTailLeaderPath + Typography.quote + ",\"pTailLeaderTxtX\":" + this.pTailLeaderTxtX + ",\"pTailLeaderTxtY\":" + this.pTailLeaderTxtY + ",\"landscapeFilmTitlePath\":\"" + this.landscapeFilmTitlePath + Typography.quote + ",\"landscapeTailLeaderPath\":\"" + this.landscapeTailLeaderPath + Typography.quote + ",\"lTailLeaderTxtX\":" + this.lTailLeaderTxtX + ",\"lTailLeaderTxtY\":" + this.lTailLeaderTxtY + ",\"logoPath\":\"" + this.logoPath + Typography.quote + ",\"fixedLogo\":" + this.fixedLogo + ",\"addWaterMarkText\":\"" + this.addWaterMarkText + Typography.quote + ",\"addWaterMarkTailLeaderPath\":\"" + this.addWaterMarkTailLeaderPath + Typography.quote + ",\"addTailLeaderTextWidth\":" + this.addTailLeaderTextWidth + ",\"addTailLeaderTextHeight\":" + this.addTailLeaderTextHeight + ",\"outputHeight\":" + this.outputHeight + '}';
    }
}
