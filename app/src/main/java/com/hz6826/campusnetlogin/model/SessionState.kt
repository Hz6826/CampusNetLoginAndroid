package com.hz6826.campusnetlogin.model

/** 当前 Wi-Fi 是否处于校园网环境。OffCampus 时界面上显示「无需连接」。 */
enum class CampusState { Unknown, OnCampus, OffCampus }

data class SessionState(
    val busy: Boolean = false,
    val status: String = "连接校园 Wi-Fi 后即可登录",
    val online: OnlineInfo? = null,
    val campus: CampusState = CampusState.Unknown,
    /** 本次网络下自动/手动登录失败过，用于提示「加入排除列表」。 */
    val loginFailed: Boolean = false,
    /** 显式绑定 Wi-Fi 被不可绕过的 VPN 拦截（EPERM），无法探测或认证校园网。 */
    val vpnBlocked: Boolean = false,
)
