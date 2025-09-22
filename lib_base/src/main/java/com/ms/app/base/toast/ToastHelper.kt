package com.ms.app.base.toast

import android.app.Application
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.ms.app.base.R
import com.ms.app.base.databinding.LayoutToastBinding

object ToastHelper {

    private var toast: Toast? = null

    private lateinit var mContext: Application

    private val mToastHandler = Looper.myLooper()?.let { Handler(it) }

    private val mBinding by lazy {
        LayoutToastBinding.inflate(LayoutInflater.from(mContext), null, false)
    }

    fun init(context: Application) {
        mContext = context
    }

    fun showToast(@StringRes stringId: Int) {
        val msg = mContext.getString(stringId)
        showToastImpl(
            msg,
            Toast.LENGTH_SHORT
        )
    }

    fun showToast(msg: String?) {
        showToastImpl(
            msg,
            Toast.LENGTH_SHORT
        )
    }

    fun showToast(msg: String?, duration: Int) {
        showToastImpl(msg, duration)
    }

    fun showToast(@StringRes stringId: Int, duration: Int) {
        val msg = mContext.getString(stringId)
        showToastImpl(msg, duration)
    }

    fun showSuccessTips(msg: String?) {
        showToastImpl(
            msg,
            Toast.LENGTH_SHORT,
            R.mipmap.widget_toast_success
        )
    }

    fun showSuccessTips(@StringRes stringId: Int) {
        val msg = mContext.getString(stringId)
        showToastImpl(
            msg,
            Toast.LENGTH_SHORT,
            R.mipmap.widget_toast_success
        )
    }

    fun showWarningTips(msg: String?) {
        showToastImpl(
            msg,
            Toast.LENGTH_SHORT,
            R.mipmap.widget_toast_warning
        )
    }

    fun showWarningTips(@StringRes stringId: Int) {
        val msg = mContext.getString(stringId)
        showToastImpl(
            msg,
            Toast.LENGTH_SHORT,
            R.mipmap.widget_toast_warning
        )
    }

    private fun showToastImpl(
        msg: String?,
        duration: Int,
        @DrawableRes drawableId: Int = 0,
    ) {
        if (msg.isNullOrEmpty()) {
            return
        }
        toast?.let {
            cancel()
            toast = null
        }
        mToastHandler?.postDelayed({
            try {
                toast = Toast(mContext)
                toast?.view = mBinding.root
                mBinding.tvToast.text = msg
                mBinding.tvToast.setCompoundDrawablesWithIntrinsicBounds(
                    drawableId,
                    0,
                    0,
                    0
                )
                toast?.setGravity(Gravity.CENTER, 0, 0)
                toast?.duration = duration
                toast?.show()
            } catch (e: Exception) {
                e.printStackTrace()
                Log.e("show tips error", "$e")
            }
        }, 50)
    }

    fun cancel() {
        toast?.cancel()
        mToastHandler?.removeCallbacksAndMessages(null)
    }

}