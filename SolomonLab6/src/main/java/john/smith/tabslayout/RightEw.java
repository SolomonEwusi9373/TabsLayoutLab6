package john.smith.tabslayout;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class RightEw extends Fragment {

    private TextView solSelectedColorTextView;
    private CheckBox solCheckHockey, solCheckBasketball, solCheckBaseball;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        // Initialize Views
        solSelectedColorTextView = view.findViewById(R.id.solSelectedColorText);
        solCheckHockey = view.findViewById(R.id.solCheckHockey);
        solCheckBasketball = view.findViewById(R.id.solCheckBasketball);
        solCheckBaseball = view.findViewById(R.id.solCheckBaseball);
        Button solSportBtn = view.findViewById(R.id.solButtonSport);

        // Listen for color result from LeftSo fragment
        getParentFragmentManager().setFragmentResultListener("colorKey", this, (requestKey, result) -> {
            String selectedColor = result.getString("selectedColor", getString(R.string.no_data));

            // Display with "Selected Color:" prefix
            String displayText = getString(R.string.selected_color) + " " + selectedColor;
            solSelectedColorTextView.setText(displayText);

            // Set the color based on the selected color
            switch (selectedColor) {
                case "Green":
                case "Vert": // French translation
                    solSelectedColorTextView.setTextColor(Color.GREEN);
                    break;
                case "Yellow":
                case "Jaune": // French translation
                    solSelectedColorTextView.setTextColor(Color.YELLOW);
                    break;
                case "Red":
                case "Rouge": // French translation
                    solSelectedColorTextView.setTextColor(Color.RED);
                    break;
                case "Other":
                    solSelectedColorTextView.setTextColor(Color.DKGRAY);
                    break;
                default:
                    solSelectedColorTextView.setTextColor(Color.GRAY);
                    break;
            }
        });

        //  Handle SPORT button click
        solSportBtn.setOnClickListener(v -> {
            StringBuilder selectedSports = new StringBuilder();

            if (solCheckHockey.isChecked()) {
                selectedSports.append(getString(R.string.sport_hockey)).append("\n");
            }
            if (solCheckBasketball.isChecked()) {
                selectedSports.append(getString(R.string.sport_basketball)).append("\n");
            }
            if (solCheckBaseball.isChecked()) {
                selectedSports.append(getString(R.string.sport_baseball)).append("\n");
            }

            //  Show selected sports in AlertDialog with sport.png image
            String displayMessage = selectedSports.length() == 0
                    ? getString(R.string.no_sports_selected)
                    : selectedSports.toString();

            new AlertDialog.Builder(getActivity())
                    .setTitle(getString(R.string.sports_selection))
                    .setMessage(displayMessage)
                    .setIcon(R.drawable.sports)
                    .setPositiveButton(getString(R.string.ok_button), null)
                    .show();
        });

        return view;
    }
}
