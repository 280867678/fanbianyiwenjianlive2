package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMLogUtils;

/* renamed from: com.umeng.analytics.pro.h */
/* loaded from: classes2.dex */
public class UMLogAnalytics {

    /* renamed from: a */
    public static final String f34144a = "事件属性集合参数为空|onEvent接口必须传入非空的属性集合。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: b */
    public static final String f34146b = "事件ID和保留字冲突|onEvent接口传入的事件ID不能和保留字冲突。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: c */
    public static final String f34148c = "事件ID为null或者为空字符串|onEvent接口传入的事件ID不能为null，也不能为空字符串。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: d */
    public static final String f34150d = "事件属性集合map没有加入K-V值|事件属性集合参数map必须添加K-V值。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: e */
    public static final String f34152e = "事件属性集合map中key值和保留字冲突|事件属性集合map中key值不能和保留字冲突。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: f */
    public static final String f34154f = "事件ID为null或者长度超过限制|事件ID不能为null、空串，且长度不能超过128个字符。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: g */
    public static final String f34156g = "事件属性集合参数为空或者事件属性集合map没有加入K-V值|事件属性集合参数map必须添加K-V值。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: h */
    public static final String f34158h = "事件属性集合map中key非法|事件属性集合参数map中key不能为非法的。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: i */
    public static final String f34160i = "事件属性集合map中value为null|事件属性集合参数map中value不能为null。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: j */
    public static final String f34162j = "事件属性集合map中value长度超过限制|事件属性集合参数map中value如果为字符串时，其长度不能超过256个字符。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: k */
    public static final String f34164k = "事件标签为null或者为空字符串|onEvent接口传入的事件标签不能为null，也不能为空字符串。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: l */
    public static final String f34166l = "事件ID为null或者长度超过限制，或事件标签长度超过限制|事件ID不能为null、空串，且长度不能超过128个字符。事件标签长度不能超过256个字符。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: m */
    public static final String f34168m = "事件ID和保留字冲突|onEvent接口传入的事件ID不能和保留字冲突。详见问题链接 " + UMLogUtils.m7109a("66946");

    /* renamed from: n */
    public static final String f34170n = "MobclickAgent.onResume接口参数不能为null|MobclickAgent.onResume接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.m7109a("66948");

    /* renamed from: o */
    public static final String f34172o = "MobclickAgent.onResume接口参数不是Activity的上下文|MobclickAgent.onResume接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.m7109a("66948");

    /* renamed from: p */
    public static final String f34174p = "MobclickAgent.onPause接口参数不能为null|MobclickAgent.onPause接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.m7109a("66948");

    /* renamed from: q */
    public static final String f34176q = "MobclickAgent.onPause接口参数不是Activity的上下文|MobclickAgent.onPause接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.m7109a("66948");

    /* renamed from: r */
    public static final String f34178r = "@ 遗漏了Mobclick.onResume函数调用|每个Activity的onResume中都必须调用MobclickAgent.onResume。详见问题链接 " + UMLogUtils.m7109a("66948");

    /* renamed from: s */
    public static final String f34180s = "@ 遗漏了Mobclick.onPaused函数调用|每个Activity的onPaused中都必须调用MobclickAgent.onPaused。详见问题链接 " + UMLogUtils.m7109a("66948");

    /* renamed from: t */
    public static final String f34182t = "MobclickAgent.onProfileSignIn接口参数 账号ID 不能为null|账号ID不能为空。详见问题链接 " + UMLogUtils.m7109a("66951");

    /* renamed from: u */
    public static final String f34184u = "MobclickAgent.onProfileSignIn接口参数 账号ID 长度超过限制|账号ID 长度不能超过64个字符。详见问题链接 " + UMLogUtils.m7109a("66951");

    /* renamed from: v */
    public static final String f34186v = "MobclickAgent.onProfileSignIn接口参数 账号来源 长度超过限制|账号来源 长度不能超过32个字符。详见问题链接 " + UMLogUtils.m7109a("66951");

    /* renamed from: w */
    public static final String f34188w = "MobclickAgent.reportError方法参数context不能为null|参数Context需要指定ApplicationContext值。详见问题链接 " + UMLogUtils.m7109a("66971");

    /* renamed from: x */
    public static final String f34190x = "MobclickAgent.reportError方法参数error不能为null，也不能为空字符串。|error参数必须是非空字符串。详见问题链接 " + UMLogUtils.m7109a("66971");

    /* renamed from: y */
    public static final String f34192y = "MobclickAgent.reportError方法 Context和Throwable参数都不能为空。|参数Context需要指定ApplicationContext值，Throwable参数传入捕获到的异常对象。详见问题链接 " + UMLogUtils.m7109a("66971");

    /* renamed from: z */
    public static final String f34194z = "MobclickAgent.onPageStart方法参数不能为null，也不能为空字符串。|参数viewName必须为非空字符串。详见链接 " + UMLogUtils.m7109a("66975");

    /* renamed from: A */
    public static final String f34102A = "MobclickAgent.onPageEnd方法参数不能为null，也不能为空字符串。|参数viewName必须为非空 字符串。详见链接 " + UMLogUtils.m7109a("66975");

    /* renamed from: B */
    public static final String f34104B = "对于页面@，onPageStart和onPageEnd调用对的参数不一致。|对于同一个页面，请先调用onPageStart，再调用onPageEnd。详见链接 " + UMLogUtils.m7109a("66975");

    /* renamed from: C */
    public static final String f34106C = "对于页面@，请确保先依序成对调用onPageStart，onPageEnd接口，再调用onPageStart接口对其它页面进行统计。|对于任意一个页面，必须依序成对调用onPageStart以及onPageEnd，不能有遗漏。详见链接 " + UMLogUtils.m7109a("66975");

    /* renamed from: D */
    public static final String f34108D = "对于页面@，请检查是否遗漏onPageStart接口调用。|对于任意一个页面，必须依序成对调用onPageStart以及onPageEnd，不能有遗漏。详见链接 " + UMLogUtils.m7109a("66975");

    /* renamed from: E */
    public static final String f34110E = "当前发送策略为：启动时发送。详见链接 " + UMLogUtils.m7109a("66976");

    /* renamed from: F */
    public static final String f34112F = "当前发送策略为: 间隔发送。间隔时间为：@秒。详见链接 " + UMLogUtils.m7109a("66976");

    /* renamed from: G */
    public static final String f34114G = "当前发送策略为: 集成测试。但是SDK未切换到调试模式，所以后台设置未生效。|如想切换到集成测试发送策略，请调用UMConfigure.setLogEnabled(true)将SDK切换到调试模式。详见链接 " + UMLogUtils.m7109a("66976");

    /* renamed from: H */
    public static final String f34116H = "当前发送策略为：集成测试。详见链接 " + UMLogUtils.m7109a("66976");

    /* renamed from: I */
    public static final String f34118I = "当前发送策略为: 准实时发送。间隔时间为：@秒。详见链接 " + UMLogUtils.m7109a("66976");

    /* renamed from: J */
    public static final String f34120J = "发送数据时发生java.net.UnknownHostException异常|友盟后端对设备端证书验证失败。请确保设备端没有运行抓包代理类程序。详见链接 " + UMLogUtils.m7109a("66978");

    /* renamed from: K */
    public static final String f34122K = "发送数据时发生javax.net.sslHandshakeException异常|导致友盟后端域名解析失败。请检查系统DNS服务器配置是否正确。详见链接 " + UMLogUtils.m7109a("66978");

    /* renamed from: L */
    public static final String f34124L = "track接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: M */
    public static final String f34126M = "registerSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: N */
    public static final String f34128N = "unregisterSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: O */
    public static final String f34130O = "getSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接: " + UMLogUtils.m7109a("67310");

    /* renamed from: P */
    public static final String f34132P = "getSuperProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: Q */
    public static final String f34134Q = "clearSuperProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: R */
    public static final String f34135R = "setFirstLaunchEvent接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: S */
    public static final String f34136S = "registerPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: T */
    public static final String f34137T = "unregisterPreProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: U */
    public static final String f34138U = "clearPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: V */
    public static final String f34139V = "getPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.m7109a("67310");

    /* renamed from: W */
    public static final String f34140W = "eventName为空，请检查|eventName参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67311");

    /* renamed from: X */
    public static final String f34141X = "请注意：map为空|track接口的参数说明，详见问题连接：" + UMLogUtils.m7109a("67311");

    /* renamed from: Y */
    public static final String f34142Y = "context参数为空｜context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67312");

    /* renamed from: Z */
    public static final String f34143Z = "propertyName参数或propertyValue参数为空｜propertyName、propertyValue参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67312");

    /* renamed from: aa */
    public static final String f34145aa = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67313");

    /* renamed from: ba */
    public static final String f34147ba = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67316");

    /* renamed from: ca */
    public static final String f34149ca = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67318");

    /* renamed from: da */
    public static final String f34151da = "trackID参数为空|trackID参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67318");

    /* renamed from: ea */
    public static final String f34153ea = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67319");

    /* renamed from: fa */
    public static final String f34155fa = "propertics参数为空|propertics参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67319");

    /* renamed from: ga */
    public static final String f34157ga = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67320");

    /* renamed from: ha */
    public static final String f34159ha = "未匹配到您传入的property参数|property参数不能匹配，" + UMLogUtils.m7109a("67320");

    /* renamed from: ia */
    public static final String f34161ia = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67321");

    /* renamed from: ja */
    public static final String f34163ja = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67322");

    /* renamed from: ka */
    public static final String f34165ka = "startLevel接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: la */
    public static final String f34167la = "finishLevel接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: ma */
    public static final String f34169ma = "failLevel接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: na */
    public static final String f34171na = "pay接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: oa */
    public static final String f34173oa = "exchange接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: pa */
    public static final String f34175pa = "buy接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: qa */
    public static final String f34177qa = "use接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: ra */
    public static final String f34179ra = "bonus接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: sa */
    public static final String f34181sa = "onAppResume接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: ta */
    public static final String f34183ta = "onAppPause接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接：" + UMLogUtils.m7109a("67340");

    /* renamed from: ua */
    public static final String f34185ua = "level参数为空|level参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67341");

    /* renamed from: va */
    public static final String f34187va = "level参数超出64 chars|level参数不能超出64 chars，详见问题连接：" + UMLogUtils.m7109a("67341");

    /* renamed from: wa */
    public static final String f34189wa = "level参数为空|level参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67341");

    /* renamed from: xa */
    public static final String f34191xa = "level参数超出64 chars|level参数不能超出64 chars，详见问题连接：" + UMLogUtils.m7109a("67341");

    /* renamed from: ya */
    public static final String f34193ya = "level参数为空|level参数不能为空，详见问题连接：" + UMLogUtils.m7109a("67341");

    /* renamed from: za */
    public static final String f34195za = "level参数超出64 chars|level参数不能超出64 chars，详见问题连接：" + UMLogUtils.m7109a("67341");

    /* renamed from: Aa */
    public static final String f34103Aa = "money参数小于0或coin参数小于0|money参数不能小于0或coin参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67342");

    /* renamed from: Ba */
    public static final String f34105Ba = "source参数小于等于0或source参数大于等于100|source参数不能小于等于0或source参数不能大于等于100，详见问题链接：" + UMLogUtils.m7109a("67342");

    /* renamed from: Ca */
    public static final String f34107Ca = "source参数小于等于0或source参数大于等于100|source参数不能小于等于0或source参数不能大于等于100，详见问题链接：" + UMLogUtils.m7109a("67342");

    /* renamed from: Da */
    public static final String f34109Da = "money参数小于0或number参数小于0或price参数小于0|money参数不能小于0或number参数不能小于0或price参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67342");

    /* renamed from: Ea */
    public static final String f34111Ea = "item参数为空|item参数不能为空，详见问题链接：" + UMLogUtils.m7109a("67342");

    /* renamed from: Fa */
    public static final String f34113Fa = "currencyAmount参数小于0或virtualAmount参数小于0|currencyAmount参数不能小于0或virtualAmount参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67343");

    /* renamed from: Ga */
    public static final String f34115Ga = "channel参数小于0或channel参数大于等于100|channel参数不能小于0或channel参数不能大于等于100，详见问题链接：" + UMLogUtils.m7109a("67343");

    /* renamed from: Ha */
    public static final String f34117Ha = "item参数为空|item参数不能为空，详见问题链接：" + UMLogUtils.m7109a("67344");

    /* renamed from: Ia */
    public static final String f34119Ia = "number参数小于0或price参数小于0|number参数不能小于0或price参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67344");

    /* renamed from: Ja */
    public static final String f34121Ja = "coin参数小于0|coin参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67345");

    /* renamed from: Ka */
    public static final String f34123Ka = "source参数小于0或source参数大于等于100|source参数不能小于0或source参数不能大于等于100，详见问题链接：" + UMLogUtils.m7109a("67345");

    /* renamed from: La */
    public static final String f34125La = "item参数为空|item参数不能为空，详见问题链接：" + UMLogUtils.m7109a("67345");

    /* renamed from: Ma */
    public static final String f34127Ma = "number参数小于0或price参数小于0|number参数不能小于0或price参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67345");

    /* renamed from: Na */
    public static final String f34129Na = "source参数小于0或source参数大于等于100|source参数不能小于0或source参数不能大于等于100，详见问题链接：" + UMLogUtils.m7109a("67345");

    /* renamed from: Oa */
    public static final String f34131Oa = "item参数为空|item参数不能为空，详见问题链接：" + UMLogUtils.m7109a("67346");

    /* renamed from: Pa */
    public static final String f34133Pa = "number参数小于0或price参数小于0|number参数不能小于0或price参数不能小于0，详见问题链接：" + UMLogUtils.m7109a("67346");
}
