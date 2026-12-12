package com.naebalovo.hidephotos.sneakphotos.vault;

import android.animation.*;
import android.animation.ObjectAnimator;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.media.MediaPlayer;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Vibrator;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.*;
import android.widget.*;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.button.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class UnlimitedActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private LinearLayout linear3;
	private TextView textview8;
	private LinearLayout linear6;
	private MaterialButton materialbutton1;
	private TextView textview7;
	private LinearLayout linear5;
	private LinearLayout linear7;
	private LinearLayout linear4;
	private TextView textview9;
	private TextView textview10;
	private TextView textview11;
	private TextView textview12;
	private TextView textview2;
	private TextView textview4;
	private TextView textview5;
	private TextView premium;
	
	private MediaPlayer media_player;
	private ObjectAnimator prem_anim = new ObjectAnimator();
	private ObjectAnimator prem_anim_bounce = new ObjectAnimator();
	private Intent intent = new Intent();
	private ObjectAnimator obj_anim = new ObjectAnimator();
	private TimerTask timer;
	private ObjectAnimator prem_anim_move = new ObjectAnimator();
	private Vibrator vibrator;
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.unlimited);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear3 = findViewById(R.id.linear3);
		textview8 = findViewById(R.id.textview8);
		linear6 = findViewById(R.id.linear6);
		materialbutton1 = findViewById(R.id.materialbutton1);
		textview7 = findViewById(R.id.textview7);
		linear5 = findViewById(R.id.linear5);
		linear7 = findViewById(R.id.linear7);
		linear4 = findViewById(R.id.linear4);
		textview9 = findViewById(R.id.textview9);
		textview10 = findViewById(R.id.textview10);
		textview11 = findViewById(R.id.textview11);
		textview12 = findViewById(R.id.textview12);
		textview2 = findViewById(R.id.textview2);
		textview4 = findViewById(R.id.textview4);
		textview5 = findViewById(R.id.textview5);
		premium = findViewById(R.id.premium);
		vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
		dialog = new AlertDialog.Builder(this);
		
		materialbutton1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), PlanComparisonActivity.class);
				startActivity(intent);
			}
		});
		
		textview7.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				media_player.reset();
				media_player.setLooping(false);
				media_player = MediaPlayer.create(getApplicationContext(), R.raw.deactivate);
				media_player.start();
				finish();
			}
		});
		
		textview12.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				dialog.setTitle("Подтверждение покупки");
				dialog.setMessage("Сервис \"HideR\" запрашивает оплату:\n\n199990 ₽\n\nОплатить?");
				dialog.setPositiveButton("Оплатить", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						SketchwareUtil.showMessage(getApplicationContext(), "Успешная оплата.");
						intent.setClass(getApplicationContext(), ScamActivity.class);
						startActivity(intent);
						media_player.setLooping(false);
						media_player.release();
					}
				});
				dialog.setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				dialog.create().show();
			}
		});
		
		premium.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				dialog.setTitle("Подтверждение покупки");
				dialog.setMessage("Сервис \"HideR\" запрашивает оплату:\n\n699990 ₽\n\nОплатить?");
				dialog.setPositiveButton("Оплатить", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						SketchwareUtil.showMessage(getApplicationContext(), "Успешная оплата.");
						intent.setClass(getApplicationContext(), ScamActivity.class);
						startActivity(intent);
						media_player.setLooping(false);
						media_player.release();
					}
				});
				dialog.setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				dialog.create().show();
			}
		});
	}
	
	private void initializeLogic() {
		textview7.setVisibility(View.GONE);
		final View decorView = getWindow().getDecorView();
		decorView.setSystemUiVisibility(
		    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
		
		    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
		    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
		
		    | View.SYSTEM_UI_FLAG_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
		media_player = MediaPlayer.create(getApplicationContext(), R.raw.activate);
		media_player.setPlaybackParams(
		    new android.media.PlaybackParams().setPitch(0.95f).setSpeed(1.0f)
		);
		media_player.start();
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						media_player = MediaPlayer.create(getApplicationContext(), R.raw.ambient);
						media_player.setPlaybackParams(
						    new android.media.PlaybackParams().setPitch(0.95f).setSpeed(1.0f)
						);
						media_player.setLooping(true);
						media_player.start();
					}
				});
			}
		};
		_timer.schedule(timer, (int)(1600));
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						textview7.setVisibility(View.VISIBLE);
					}
				});
			}
		};
		_timer.schedule(timer, (int)(3500));
	}
	
	@Override
	public void onBackPressed() {
		vibrator.vibrate((long)(2000));
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}