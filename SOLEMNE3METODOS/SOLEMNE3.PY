import statsmodels.api as sm

X = df[['Minutos_Paseo', 'Calidad_Comida', 'Puntaje_Veterinario', 'Horas_Sueno_Mascota']]
X = sm.add_constant(X)
y = df['Bienestar_Mascota']

model = sm.OLS(y, X).fit()
print(model.summary())

# Test de normalidad de residuos
shapiro_stat, shapiro_p = stats.shapiro(model.resid)
print(f"Shapiro-Wilk: stat={shapiro_stat:.4f}, p_val={shapiro_p:.4e}")

# Predicción
pred_data = pd.DataFrame([{'const': 1, 'Minutos_Paseo': 45, 'Calidad_Comida': 6.0, 
                           'Puntaje_Veterinario': 5.0, 'Horas_Sueno_Mascota': 9.5}])
print(f"Predicción: {model.predict(pred_data)[0]:.4f}")