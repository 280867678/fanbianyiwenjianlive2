package com.toad.jccustomer.bean;

import java.io.Serializable;

/* loaded from: classes5.dex */
public class ProblemBean implements Serializable {
    public String createBy;
    public String createTime;

    /* renamed from: id */
    public String f48646id;
    public int isUseful;
    public String name;
    public String parentId;
    public int problemType;
    public String problemTypeName;
    public int repositoryId;
    public int repositoryProblemId;
    public String solution;
    public int status;
    public int usefulCount;
    public int usefulRate;
    public int uselessCount;
    public int uselessRate;

    public String getCreateBy() {
        return this.createBy;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getId() {
        return this.f48646id;
    }

    public int getIsUseful() {
        return this.isUseful;
    }

    public String getName() {
        return this.name;
    }

    public String getParentId() {
        return this.parentId;
    }

    public int getProblemType() {
        return this.problemType;
    }

    public String getProblemTypeName() {
        return this.problemTypeName;
    }

    public int getRepositoryId() {
        return this.repositoryId;
    }

    public int getRepositoryProblemId() {
        return this.repositoryProblemId;
    }

    public String getSolution() {
        return this.solution;
    }

    public int getStatus() {
        return this.status;
    }

    public int getUsefulCount() {
        return this.usefulCount;
    }

    public int getUsefulRate() {
        return this.usefulRate;
    }

    public int getUselessCount() {
        return this.uselessCount;
    }

    public int getUselessRate() {
        return this.uselessRate;
    }

    public void setCreateBy(String str) {
        this.createBy = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setId(String str) {
        this.f48646id = str;
    }

    public void setIsUseful(int i) {
        this.isUseful = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public void setProblemType(int i) {
        this.problemType = i;
    }

    public void setProblemTypeName(String str) {
        this.problemTypeName = str;
    }

    public void setRepositoryId(int i) {
        this.repositoryId = i;
    }

    public void setRepositoryProblemId(int i) {
        this.repositoryProblemId = i;
    }

    public void setSolution(String str) {
        this.solution = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUsefulCount(int i) {
        this.usefulCount = i;
    }

    public void setUsefulRate(int i) {
        this.usefulRate = i;
    }

    public void setUselessCount(int i) {
        this.uselessCount = i;
    }

    public void setUselessRate(int i) {
        this.uselessRate = i;
    }
}
